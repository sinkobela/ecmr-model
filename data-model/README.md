# Data Model

This directory contains the core Java classes representing the eCMR data model.

## Structure

- `src/main/java/...`: Domain classes (e.g., CMR, Party, Goods, etc.)
- `src/test/java/...`: Unit tests for data model validation and serialization

## Build & Usage

To compile and use this model with Maven:

```bash
mvn clean install
```

The data model is used as a shared dependency by the `ecmr-backend` and other components.

## Notes

- The model is versioned semantically.
- Do not add transport logic here — only pure domain representation.
