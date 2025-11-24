### HOW TO RUN PROJECT
git clone https://github.com/jojo-10s/pagination.git
cd pagination

# Windows
mvnw.cmd spring-boot:run
mvnw.cmd clean package -DskipTests

# macOS/Linux
./mvnw spring-boot:run
./mvnw clean package -DskipTests

# Access Application
http://localhost:8080/swagger-ui/index.html#/user-controller/getUsers

# Example Request :
http://localhost:8080/api/users?page=1&size=10

# Example Response :

{
  "page": 1,
  "size": 10,
  "totalItems": 30,
  "totalPages": 3,
  "data": [
    {
      "id": 1,
      "age": 29,
      "email": "emily.johnson@x.dummyjson.com",
      "firstName": "Emily",
      "lastName": "Johnson"
    },
    {
      "id": 2,
      "age": 36,
      "email": "michael.williams@x.dummyjson.com",
      "firstName": "Michael",
      "lastName": "Williams"
    },
    {
      "id": 3,
      "age": 43,
      "email": "sophia.brown@x.dummyjson.com",
      "firstName": "Sophia",
      "lastName": "Brown"
    },
    {
      "id": 4,
      "age": 46,
      "email": "james.davis@x.dummyjson.com",
      "firstName": "James",
      "lastName": "Davis"
    },
    {
      "id": 5,
      "age": 31,
      "email": "emma.miller@x.dummyjson.com",
      "firstName": "Emma",
      "lastName": "Miller"
    },
    {
      "id": 6,
      "age": 23,
      "email": "olivia.wilson@x.dummyjson.com",
      "firstName": "Olivia",
      "lastName": "Wilson"
    },
    {
      "id": 7,
      "age": 39,
      "email": "alexander.jones@x.dummyjson.com",
      "firstName": "Alexander",
      "lastName": "Jones"
    },
    {
      "id": 8,
      "age": 28,
      "email": "ava.taylor@x.dummyjson.com",
      "firstName": "Ava",
      "lastName": "Taylor"
    },
    {
      "id": 9,
      "age": 34,
      "email": "ethan.martinez@x.dummyjson.com",
      "firstName": "Ethan",
      "lastName": "Martinez"
    },
    {
      "id": 10,
      "age": 32,
      "email": "isabella.anderson@x.dummyjson.com",
      "firstName": "Isabella",
      "lastName": "Anderson"
    }
  ]
}
