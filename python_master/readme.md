# SDV with Python

Examples for generating synthetic data with the [Synthetic Data Vault (SDV)](https://sdv.dev/).

## Getting started

Install SDV with `uv`:

```bash
uv add sdv
```

## Example

[Open the Gaussian Copula notebook in Google Colab](https://colab.research.google.com/drive/1MCTkTj9-93Ei-cLDQoj9AXaqPhpue7a3?usp=sharing).

## References

- [Gaussian Copula Synthesizer](https://docs.sdv.dev/sdv/modeling/single-table-synthesizers/gaussiancopulasynthesizer) — generate synthetic tabular data.
- [Database API](https://docs.sdv.dev/sdv/integration/db/api) — import training data and export synthetic data.
- [PostgreSQL integration](https://docs.sdv.dev/sdv/integration/db/integration/postgresql) — requires SDV Enterprise's AI Connectors Bundle and the optional `db-postgresql` dependency (PostgreSQL 18+).
- [Reading Data](https://docs.sdv.dev/sdv/explore/sdv-community) — import training data from a database.

