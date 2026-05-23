from flask import Flask, jsonify
from flask_cors import CORS
from vosk import Model, KaldiRecognizer
import sounddevice as sd
import queue
import json
import re
from datetime import datetime, timedelta

# Flask app setup
app = Flask(__name__)
CORS(app)

# Load Vosk model
model = Model("vosk-model-en-us-0.22")

# Queue for audio input
q = queue.Queue()

# Callback to receive mic data
def callback(indata, frames, time, status):
    if status:
        print("⚠️ Mic status:", status)
    q.put(bytes(indata))
grammar = """
[
    "book flight from delhi to mumbai",
    "book flight from hyderabad to chennai",
    "book flight from bangalore to kolkata",
    "cancel booking",
    "one passenger",
    "two passengers",
    "three passengers",
    "april twenty fifth",
    "may second"
]
"""
@app.route('/listen', methods=['GET'])
def listen():
    rec = KaldiRecognizer(model, 16000, grammar)
    print("\n🎙️ Speak your booking command...")

    with sd.RawInputStream(samplerate=16000, blocksize=8000, dtype='int16',
                           channels=1, callback=callback):
        while True:
            data = q.get()
            if rec.AcceptWaveform(data):
                result = rec.Result()
                text = json.loads(result).get("text", "")
                print("👉 RAW VOSK TEXT:", text)

                parsed = parse_command(text)
                print("✅ Parsed Response:", parsed)
                return jsonify(parsed)

def parse_command(command):
    command = command.lower()
    print("🔎 Processing:", command)

    # Mishearing corrections
    command = command.replace("i'm", "from delhi")
    command = command.replace("right from", "from")
    command = command.replace("the lead", "delhi")
    command = command.replace("the", "delhi") if "from" not in command else command
    command = command.replace("little mumbai", "to mumbai")

    # Word-to-number conversion
    word_to_num = {
        "one": "1", "two": "2", "three": "3", "four": "4",
        "five": "5", "six": "6", "seven": "7", "eight": "8"
    }
    for word, num in word_to_num.items():
        command = command.replace(word, num)

    # Extract fields
    source = re.search(r'from (\w+)', command)
    destination = re.search(r'to (\w+)', command)
    date = re.search(r'on (\w+ \d+)', command)
    passengers = re.search(r'(?:for )?(\d+)(?: passenger)?', command)

    parsed = {
        "source": source.group(1).capitalize() if source else "Hyderabad",
        "destination": destination.group(1).capitalize() if destination else "Kerala",
        "date": (datetime.now() + timedelta(days=1)).strftime("%Y-%m-%d"),
        "passengers": int(passengers.group(1)) if passengers else 1
    }

    # Date conversion
    if date:
        try:
            dt = datetime.strptime(date.group(1) + " 2025", "%B %d %Y")
            parsed["date"] = dt.strftime("%Y-%m-%d")
        except:
            parsed["date"] = ""

    return parsed
@app.route("/cancel", methods=["GET"])
def cancel_by_voice():
    rec = KaldiRecognizer(model, 16000, grammar)
    print("\n🎙️ Speak the cancellation command...")

    with sd.RawInputStream(samplerate=16000, blocksize=8000, dtype='int16',
                           channels=1, callback=callback):
        while True:
            data = q.get()
            if rec.AcceptWaveform(data):
                result = rec.Result()
                text = json.loads(result).get("text", "")
                print("👉 RAW CANCEL TEXT:", text)

                # Extract booking ID from voice command like "cancel booking with ID 5"
                match = re.search(r'id (\d+)', text, re.IGNORECASE)
                booking_id = match.group(1) if match else ""

                print("✅ Detected Booking ID:", booking_id)

                return jsonify({
                    "bookingId": booking_id
                })


if __name__ == '__main__':
    app.run(port=5500)
