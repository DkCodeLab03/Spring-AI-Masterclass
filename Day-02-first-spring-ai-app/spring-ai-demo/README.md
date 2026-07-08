## 📖 How to Use This Repository

This repository is organized by lesson to make it easy to follow along with the YouTube series.

* Each **Day-XX** folder corresponds to a specific video in the Spring AI Masterclass.
* Open the folder for the lesson you are watching.
* Follow the `README.md` (if available) for that lesson.
* The `spring-ai-demo` project contains the complete source code demonstrated in the video.
* Clone the repository once and navigate to the required day's project.

### Clone the Repository

```bash
git clone <repository-url>
cd Spring-AI-Masterclass
```

### Navigate to a Lesson

Example:

```bash
cd Day-02-first-spring-ai-app/spring-ai-demo
```

### Run the Application

Ensure you have the following installed:

* Java 21+
* Maven
* Ollama
* llama3.2 model

Start Ollama:

```bash
ollama run llama3.2
```

Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

For Windows:

```cmd
mvnw.cmd spring-boot:run
```

Happy Learning! 🚀

