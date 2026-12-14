# COMP301 – gRPC Product Service 

Name:Fatih Tunc
Student Number:20241602058
Course:COMP301 – Software Architectures
Assignment: Building a gRPC-Based Product Service


This repository is the starter project for the COMP301 gRPC / Protocol Buffers laboratory.



## Technology baseline

- Java 21
- Maven 3.9.x (or a compatible later Maven 3.x release)
- gRPC Java `1.86.0`
- Protocol Buffers Java / `protoc` `3.25.9`
- `protobuf-maven-plugin` `0.6.1`
- `os-maven-plugin` `1.7.1`

The gRPC and Protobuf versions are pinned in `pom.xml` so all students build against the same dependency set. The gRPC version and Maven code-generation configuration follow the gRPC Java project's published Maven example. See the official references linked below.

## Before you start

1. Install a JDK 21 distribution.
2. Install Maven 3.9.x and check `java -version` and `mvn -version`.
3. Open this directory as a Maven project in IntelliJ IDEA or another Java IDE.
4. Read the assignment handout.

## Implementation order

- Completed Protocol Buffers contract using proto3.
- Implemented Product, ProductRequest, ProductListRequest and ProductListResponse.
- Implemented ProductRepository with seven sample products.
- Implemented ProductServiceImpl with three RPC methods.
- Implemented ProductServer on port 9090.
- Implemented ProductClient using a ManagedChannel and blocking stub.
- Added NOT_FOUND error handling.
- Added two-second deadline handling.
- Implemented server-side streaming.## Build and generate Java sources

After completing the `.proto` contract, run:

```bash
mvn clean compile
```

The Maven lifecycle runs the Protobuf compiler and gRPC Java code generator. Generated files are placed under `target/generated-sources/`; do not edit or commit them. If you change the `.proto` contract, rerun `mvn clean compile`.

## Run the application

Open two terminals in the project root. After implementing the main classes:

**Terminal 1 – server**

```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```

**Terminal 2 – client**

```bash
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

The client should connect to `localhost:9090`. If you change the host or port, update both the code and this README.

## Required repository contents at submission

- Completed `src/main/proto/product.proto`
- Implemented repository, server and client source files
- `pom.xml`
- This README updated with your name(s), student number(s), exact run instructions and any incomplete features

Do not commit `target/`, generated code, passwords, tokens or private keys. Use meaningful commit messages. If your repository is private, grant the instructor access before submitting the URL.

## Useful Maven commands

```bash
mvn clean                 # Remove generated/compiled build output
mvn generate-sources      # Generate Protobuf and gRPC sources
mvn clean compile         # Generate sources and compile the application
mvn package               # Build the project JAR
```
## Additional Tasks

- [x] ProductRequest serialization and deserialization.
- [x] Add and display the Product rating field.

## Notes

- The project uses an in-memory product repository.
- The gRPC server runs on localhost:9090.
- The server must be started before the client.
- Generated Java files under target/ should not be edited manually.
## Official technical references

- [gRPC Java – official repository and Maven code-generation example](https://github.com/grpc/grpc-java)
- [gRPC Java – generated code guide](https://grpc.io/docs/languages/java/generated-code/)
- [Protocol Buffers – proto3 language guide](https://protobuf.dev/programming-guides/proto3/)
