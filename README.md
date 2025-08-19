# 🗣️ SpeakBoard – AI Hands-Free Typing App  

SpeakBoard is an **AI-powered speech-to-text application** designed for accessibility.  
It uses **Whisper AI** to provide 95%+ accurate voice typing with multilingual support.  
Built with **Python + Flask**, it enables hands-free typing and voice commands.  

---

## 🚀 Features
- 🎙️ Speech-to-text conversion with high accuracy  
- 🌍 Multilingual support  
- 🖥️ Voice commands: new line, undo, search  
- 📱 Deployable Android module for mobile users  
- ⚡ Works in low-connectivity environments  

---

## 🛠️ Tech Stack
- Python, Flask, Whisper AI, Java (Android integration), Docker  

---

## 🔧 Installation
```bash
# clone the repo
git clone https://github.com/Bhartikush/SpeakBoard.git
cd SpeakBoard

# create virtual environment (optional)
python -m venv venv
source venv/bin/activate   # Mac/Linux
venv\Scripts\activate      # Windows

# install requirements
pip install -r requirements.txt

# run the app
python app.py
