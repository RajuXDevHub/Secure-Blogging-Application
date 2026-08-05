# 📝 Blogging Application

A full-stack **Blogging Application** built using **Spring Boot**, **Spring MVC**, **Spring Data JPA**, **Thymeleaf**, and **MySQL**. The application provides a clean interface for managing blog posts with complete CRUD (Create, Read, Update, Delete) functionality.

This project focuses primarily on backend development while integrating a responsive frontend using Thymeleaf templates and Bootstrap.

---

## 🚀 Features

- ✅ Create a new blog post
- ✅ View all blog posts
- ✅ Update existing blog posts
- ✅ Delete blog posts
- ✅ Responsive UI with Bootstrap
- ✅ MVC Architecture
- ✅ Database persistence using MySQL
- ✅ Spring Data JPA integration
- ✅ Server-side rendering using Thymeleaf

---

## 🛠 Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

### Frontend
- HTML5
- CSS3
- Bootstrap 5
- Thymeleaf

### Database
- MySQL

### Build Tool
- Maven

---

## 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.blog
│   │       ├── Controller
│   │       ├── Model
│   │       ├── Repository
│   │       └── BloggingProjectApplication.java
│   │
│   └── resources
│       ├── templates
│       │   ├── index.html
│       │   ├── new_post.html
│       │   └── edit_post.html
│       └── application.properties
```

---

## 📌 Application Workflow

```
User
   │
   ▼
Thymeleaf Views
   │
   ▼
Spring MVC Controller
   │
   ▼
Spring Data JPA Repository
   │
   ▼
MySQL Database
```

---

## ⚙️ Installation

### Clone the Repository

```bash
git clone https://github.com/your-username/blogging-application.git
```

```bash
cd blogging-application
```

---

## 🗄 Configure Database

Create a MySQL database.

```sql
CREATE DATABASE blogpost;
```

Update your `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blogpost
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Run the Project

Using Maven

```bash
mvn spring-boot:run
```

or

Run

```
BloggingProjectApplication.java
```

from your IDE.

---

## 🌐 Access the Application

```
http://localhost:8080/
```

---

## 📖 Available Functionalities

### Home Page

Displays all available blog posts.

---

### Create Blog Post

- Enter Title
- Enter Author
- Write Content
- Publish Post

---

### Update Blog Post

- Enter Post ID
- Edit Details
- Save Changes

---

### Delete Blog Post

- Enter Post ID
- Delete Post

---

## 🧩 Entity

### Post

| Field | Type |
|--------|------|
| id | Integer |
| title | String |
| author | String |
| content | String |

---

## 📸 Screenshots

You can add screenshots here after deployment.

```
screenshots/
    home.png
    create-post.png
    edit-post.png
```

Example

```md
![Home](screenshots/home.png)

![Create Post](screenshots/create-post.png)

![Edit Post](screenshots/edit-post.png)
```

---

## 📈 Future Improvements

- User Authentication
- Spring Security
- JWT Authentication
- Categories
- Comments
- Rich Text Editor
- Search Functionality
- Pagination
- REST API Version
- Image Upload
- Cloud Deployment

---

## 🎯 Learning Outcomes

Through this project, I gained hands-on experience with:

- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate ORM
- CRUD Operations
- Thymeleaf
- MySQL Integration
- MVC Architecture
- Form Handling
- Bootstrap UI Development

---

## 🤝 Contributing

Contributions are welcome.

Feel free to fork this repository and submit a pull request.

---

## 📄 License

This project is developed for learning purposes.

---

## 👨‍💻 Author

**Raju Chowdhury**

Java Backend Developer

GitHub: (https://github.com/RajuXDevHub)

LinkedIn: (https://www.linkedin.com/in/raju-x-chowdhury/)

---

⭐ If you found this project helpful, don't forget to star the repository.
