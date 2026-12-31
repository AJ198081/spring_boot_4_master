import pandas as pd
from pathlib import Path

from sdv.metadata import Metadata
from sdv.single_table import GaussianCopulaSynthesizer
from sqlalchemy import create_engine

TABLE_NAME = "customers"

engine = create_engine("postgresql+psycopg://myuser:secret@localhost:7000/mydatabase")

try:
    with engine.connect() as db_connection:
        df = pd.read_sql_query(f"SELECT * FROM {TABLE_NAME}", db_connection)

        print(f"Fetched {df.shape[0]} entries from table - {TABLE_NAME}")
except Exception as e:
    print(f"Error: {e}")

metadata = Metadata.detect_from_dataframes(
    data={f"{TABLE_NAME}": df},
    infer_sdtypes=True,
    infer_keys='primary_only',
)

metadata.validate()

if not Path("customers_metadata.json").is_file():
    metadata.save_to_json("customers_metadata.json")

synthesizer = GaussianCopulaSynthesizer(metadata)

synthesizer.fit({f"{TABLE_NAME}": df})

synthetic_data = synthesizer.sample(num_rows=10)

# print(synthetic_data[TABLE_NAME].head())

print(
    f"About to add {synthetic_data[TABLE_NAME].shape[0]} entries to table - `"
    f"{TABLE_NAME}_synthetic`",
)

try:
    with engine.begin() as transactional_connection:

        synthetic_data[TABLE_NAME].to_sql(
            name=TABLE_NAME + "_synthetic",
            con=transactional_connection,
            if_exists='replace',
            index=False,
        )

finally:
    engine.dispose()
