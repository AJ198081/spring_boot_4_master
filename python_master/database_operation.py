from dataclasses import dataclass

import psycopg
from psycopg.rows import class_row


@dataclass
class Person:
    id: int
    name: str
    age: int

#  https://www.psycopg.org/psycopg3/docs/advanced/rows.html#row-factories
with psycopg.connect(
        "dbname=mydatabase host=localhost port=7000 user=myuser password=secret",
        row_factory=class_row(Person)) as conn:
    with conn.cursor() as cur:

        cur.execute("""
        SET search_path TO public
        """)

        cur.execute("""
                    CREATE TABLE IF NOT EXISTS person
                    (
                        id   SERIAL PRIMARY KEY,
                        name VARCHAR(50),
                        age  INT
                    );
                    """)

        cur.execute("""
                    INSERT INTO person (name, age)
                    VALUES (%(name)s, %(age)s)
                    returning id, name, age;
                    """, {"name": "John Doe", "age": 30})

        person = cur.fetchone()

        cur.execute("""
                    SELECT *
                    FROM person
                    WHERE id = %(id)s;
                    """, {"id": person.id})

        result = cur.fetchone()

        print(result.name)

        cur.execute("""
                    UPDATE person
                    SET age  = %(age)s,
                        name = %(name)s
                    WHERE id = %(id)s;
                    """, {"age": 41, "id": person.id, "name": "Simon Roger"})

        result = cur.execute("""
                             SELECT *
                             FROM person
                             WHERE id = %(id)s;
                             """, {"id": person.id}).fetchone()

        print(result.name, result.age, result.id)
