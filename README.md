🍫 Chocolate Factory – Smart Chocolate Management System  

Welcome to **Chocolate Factory**, a fun yet practical project built with Spring Boot that demonstrates how to design a well-structured REST API.  
This project doesn’t just manage chocolates – it shows how a real-world backend system can be cleanly separated into layers, making it scalable, maintainable, and developer-friendly.  

---

✨ What Does Chocolate Factory Do?  

Imagine running a chocolate shop 🍬. You don’t just store chocolate bars—you manage their details (name, type, price), provide images for your customers, and allow easy access to information.  

That’s exactly what **Chocolate Factory** does:  

- ✅ Lets you add chocolates with details like name, type, and price  
- ✅ Automatically assigns images to chocolates  
- ✅ Serves those images through HTTP so they can be used in any frontend app  
- ✅ Returns data in clean **JSON format**, ready for integration  
- ✅ Built with industry standards: Controller → Service → Data/Resources  

It’s like a **mini digital chocolate store backend**!  

---

📦 How it's beginner friendly?  

The project structure is divided into easy to understand packages like :-

- **`controller`** → The API gateway. Handles HTTP requests and decides what action to take. Example: `ChocolateController` exposes `/chocolates` endpoint.  

- **`services`** → The business brain 🧠. All logic (like assigning chocolate images, managing price rules, etc.) lives here. Keeps controllers clean and simple.  

- **`chocolate`** → The model/entity. Defines what a chocolate actually is in our system (id, name, type, price, image path).  

- **`image`** → Helper logic for mapping chocolates to their respective image files. Makes it easy to plug in new chocolates with new images.  

- **`resources/static/images`** → Where the real chocolate “faces” live 🍫. Add a `kitkat.png` or `perk.png`, and they’re instantly available at `http://localhost:8080/images/kitkat.png`.  

This separation of concerns makes the project **easy to extend, debug, and maintain** – just like a real startup project.  

---

🚀 Why You’ll Enjoy It  

- 📡 **RESTful APIs** – Fully JSON-based, easy to integrate with web or mobile apps  
- 🎨 **Image Serving** – No complex setup, just drop an image in `/images` and it’s live  
- 🧩 **Layered Architecture** – Shows students/devs how to structure a Spring Boot app properly  
- 🛠 **Beginner-Friendly** – Perfect starter project for learning **Java Spring Boot**  
- 🌍 **Real-World Simulation** – Represents how actual ecommerce/product APIs are designed  

---

🔮 Future Scope  

This project is a **foundation** – from here, it can easily evolve into a more powerful system:  

- 🗄 Add a database (MySQL/Postgres) for persistent chocolate storage  
- 🔄 Implement update & delete endpoints for chocolates  
- 🖥 Build a frontend with React/Angular to display chocolates dynamically  
- 🔐 Add authentication (JWT/OAuth) to secure APIs  
- 📊 Extend to a full inventory management system  

---

 ❤️ Why did I built This  

First things first, ofcourse my love for chocolates 😋 and also Chocolate Factory is not just a coding exercise. It’s a showcase of clean backend design and a fun way to learn how REST APIs and static resources work together in Spring Boot.    

---

Crafted with passion, caffeine ☕, and of course… chocolates 🍫.  
Built to inspire developers to learn Spring Boot the right way.  

---
