# File Integrity Monitor

A Java tool that detects when files have been changed, using SHA-256 hashes.

## How it works
1. Calculates a SHA-256 hash (a fingerprint) of a file.
2. Saves the hash as a trusted baseline.
3. On later runs, compares the current hash to the baseline and warns if the file has changed.

## Built with
- Java
- NetBeans

## Planned features
- Monitor a whole folder
- Report changed, new and deleted files
- Command-line options
- Simple GUI
