FROM eclipse-temurin:17

WORKDIR /app

COPY . /app

RUN mkdir -p out

RUN javac -cp "lib/mysql-connector-j.jar" -d out $(find src -name "*.java")

CMD ["java", "-cp", "out:lib/mysql-connector-j.jar", "app.Main"]