import pandas as pd

from sdv.metadata import Metadata
from sdv.single_table import GaussianCopulaSynthesizer
from sqlalchemy import create_engine

TABLE_NAME = "customers"

engine = create_engine(
    "postgresql+psycopg://myuser:secret@localhost:7000/mydatabase",
)

try:
    with engine.connect() as conn:
        df = pd.read_sql_query(f"SELECT * FROM {TABLE_NAME}", conn)
except Exception as e:
    print(f"Error: {e}")

df["date_of_birth"] = pd.to_datetime(df["date_of_birth"])

metadata = Metadata.detect_from_dataframes(
    data={f"{TABLE_NAME}": df},
    infer_sdtypes=True,
    infer_keys='primary_only',
)

metadata.validate()

# metadata.save_to_json("customers_metadata.json")

synthesizer = GaussianCopulaSynthesizer(metadata)

synthesizer.fit({f"{TABLE_NAME}": df})

synthetic_data = synthesizer.sample(num_rows=50000)

print(synthetic_data)

try:
    with engine.begin() as conn:

        synthetic_data[TABLE_NAME].to_sql(
            name=TABLE_NAME + "_synthetic",
            con=conn,
            if_exists='replace',
            index=False,
        )

finally:
    engine.dispose()
