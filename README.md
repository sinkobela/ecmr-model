# eCMR Data Model

The **eCMR data model** defines the standardized structure and semantics for an
electronic Consignment Note (eCMR). It is a core component in the eCMR ecosystem
and is **mandatory** for any implementation of the eCMR API.

## Purpose

This data model ensures that all eCMR-related data exchanged through the eCMR
API adheres to a consistent, interoperable structure. It provides the foundation
for validation, integration, and digital processing of transport documents
across systems and organizations.

## Getting Started

> **If you are new to the eCMR project, please start by exploring
the [`eCMR Backend`](https://gitlab.com/openlogistics/ecmr-backend)**.
> In particular, read its [README.md](https://gitlab.com/openlogistics/ecmr-backend/-/blob/main/README.md)
> and visit the backend's [documentation section](https://gitlab.com/openlogistics/ecmr-backend/-/tree/main/docs)
> to understand the API structure and system architecture.

## Key Features

- Well-defined schema describing all entities and fields relevant to eCMR
- Mandatory for use by the eCMR API
- Promotes interoperability across logistics systems
- Supports extensions for domain-specific needs

## Project Structure

    ecmr-model/
    ├── data-model/ # Java source code
    ├── documentation/ # Additional documentation
    ├── README.md # Project description
    ├── CHANGELOG.md # Version history of the eCMR data model
    ├── LICENSE # Licensing information
    └── CONTRIBUTING.md # Contribution guidelines

## Example

Here's an example of an eCMR:
> data-model/example/example_eCMR.json

## Technologies Used

These technologies are used

- Java 17
- Spring Boot 3.4.5

## Documentation

For more details, please refer to the `documentation` directory.

For a full overview of the eCMR project architecture, API and integration patterns, please see the:
[eCMR Backend Documentation](https://git.openlogisticsfoundation.org/wg-electronictransportdocuments/ecmr/ecmr-backend/-/tree/main/documentation)

## Contributing

We welcome contributions from the community! Please read
our [CONTRIBUTING.md](./CONTRIBUTING.md) for guidelines and setup instructions.

## License

Licensed under the Open Logistics Foundation License 1.3.
For details on the licensing terms, see the LICENSE file.

## Versioning

This component follows Semantic Versioning.

## Maintainers & Contact

This component is maintained by the **Open Logistics Foundation Working Group "
Electronic Transport Documents"**.

Maintainers:

* Björn Krämer: (bjoern.kraemer@iml.fraunhofer.de)
* Jens Leveling: (jens.leveling@iml.fraunhofer.de)

For general inquiries, please contact info@openlogisticsfoundation.org or visit
the [official website](https://openlogisticsfoundation.org).
