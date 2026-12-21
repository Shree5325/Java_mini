
FROM eclipse-temurin:21-jdk

WORKDIR /app

RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*

COPY pom.xml .
RUN mvn dependency:copy-dependencies -DoutputDirectory=lib

COPY Main.java .

RUN javac -cp "lib/*" Main.java

CMD ["java", "-cp", ".:lib/*", "Main"]
