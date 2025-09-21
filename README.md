TextEncoderDecoder Java Application
Overview
A simple Java console app that encodes and decodes text messages using a letter-shifting (Caesar cipher) algorithm. Users select a shift value and can process multiple messages interactively.

Features
Encode or decode text by shifting letters (A–Z, a–z) with a custom shift amount.

Supports multiple messages per run, menu navigation, and resetting the shift.

Handles invalid user input and ignores non-alphabetic characters during shifting.

How to Run
Compile:
javac TextEncoderDecoder.java

Run:
java TextEncoderDecoder

Follow prompts to set a shift number, then choose menu options to encode or decode messages.

Sample Usage
Input: "Hello World", shift 3 → Encoded: "Khoor Zruog"

Can process "Hello;Java" as two messages in one go.

Requirements
JDK 8 or higher

Console/terminal access

