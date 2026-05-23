⚙️ Prerequisites



The following software must be installed before running the project.



\## Java JDK 17 or Above

Download Java:

https://www.oracle.com/java/technologies/downloads/ 



\## Eclipse IDE for Enterprise Java Developers

Download Eclipse:

https://www.eclipse.org/downloads/

Recommended Package:

Eclipse IDE for Enterprise Java and Web Developers



\## Apache Tomcat 10

Download Tomcat:

https://tomcat.apache.org/download-10.cgi

Configure Apache Tomcat inside Eclipse IDE.



\## MySQL Server 8.0

Download MySQL:

https://dev.mysql.com/downloads/mysql/



\## Python 3.10 or Above

Download Python:

https://www.python.org/downloads/





\## Voice Recognition Setup

Step 1: Open Voice Server Folder

Navigate to:

voice-server



Step 2: Install Required Python Packages

Run:

pip install flask

pip install flask-cors

pip install vosk

pip install sounddevice



Or install all together:

pip install flask flask-cors vosk sounddevice



Step 3: Download Vosk Speech Model

Download Vosk model from:

https://alphacephei.com/vosk/models

Recommended Model:

vosk-model-en-us-0.22



Step 4: Extract Model

Extract the downloaded model inside:

voice-server/



Final structure:

voice-server

│

├── voice\_server.py

└── vosk-model-en-us-0.22



Step 5: Run Voice Server

Open terminal inside voice-server folder and run:

python voice\_server.py

If successful:

Running on http://127.0.0.1:5500





\## Java Project Setup

Step 1: Import Project into Eclipse

Open Eclipse IDE

Click File → Import

Existing Dynamic Web Project / Maven Project

Select skywings-java-app



Step 2: Configure Apache Tomcat

Open Servers Tab

Add Apache Tomcat 10

Deploy skywings-java-app



Step 3: Add MySQL Connector JAR

Download:

https://dev.mysql.com/downloads/connector/j/

Add MySQL Connector JAR to:

Build Path

OR

WEB-INF/lib



Step 4: Verify Database Connection







\## Running the Project

Step 1

Start MySQL Server



Step 2

Start Python Voice Server

python voice\_server.py



Step 3

Start Apache Tomcat Server from Eclipse



Step 4

Open Browser

http://localhost:8080/skyWingsProject/





\## Important Notes

Voice recognition accuracy may vary depending on:

microphone quality

pronunciation

background noise

Voice recognition works best with:

slow speech

clear pronunciation

supported city names

Ensure Flask Voice Server is running before using voice commands.

