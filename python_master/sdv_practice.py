from sdv import *
import pandas as pd

import psycopg
from psycopg.rows import class_row


with psycopg.connect(
        "dbname=mydatabase host=localhost port=7000 user=myuser password=secret") as conn:
    df = pd.read_sql_query("SELECT * FROM customers", conn)

    print(df.head())







metadata = SingleTableMetadata()

