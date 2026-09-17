import pandas as pd

a = pd.DataFrame(
    {
        "id": [1, 2, 3, 4],
        "name": ["anu", "radha", "shiv", "nila"],
        "marks": [100, 90, 99, 90],
    },
    index=["row1", "row2", "row3", "row4"],
)

print(a[(a["marks"] > 90) & (a["id"] > 2)])
