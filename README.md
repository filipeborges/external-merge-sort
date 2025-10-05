# External merge sort algorithm implementation

Implementation of external merge sort algorithm on
memory constrained application.

The memory constraint is implemented by using Xmx JVM parameter
with a value of 32 megabytes.

The database contains 1 million records and cannot be sorted
on memory (does not fit on the 32mb heap).

This is a work in progress.

## How to run
`./run.sh`