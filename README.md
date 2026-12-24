# File Integrity Monitor

A Java command-line tool that detects when files in a folder have been modified, added or deleted, using SHA-256 hashes.

## Why it matters
Attackers often change system files, plant malware or edit logs to hide their tracks. File integrity monitoring is a standard defensive technique used by tools like Tripwire and AIDE. This project is a small version of that idea.

## How it works
1. Scans every file in the `watched` folder and calculates its SHA-256 hash (a unique fingerprint).
2. Saves the file names and hashes to `baseline.txt`. This is the trusted baseline.
3. On later runs, scans the folder again and compares it to the baseline.

| Result | Meaning |
|---|---|
| MODIFIED | The file's hash is different from the baseline |
| NEW | The file is not in the baseline |
| DELETED | The file is in the baseline but is now missing |
| OK | No changes found |

## How to run
1. Clone or download this repository and open it in NetBeans.
2. Create a folder called `watched` in the project folder and put some files in it.
3. Run the project (F6).
4. Type `1` to create the baseline.
5. Change, add or delete files in `watched`, then run again and type `2` to check for changes.

## Built with
- Java
- NetBeans
- SHA-256 (`java.security.MessageDigest`)

## Features
- [x] SHA-256 file hashing
- [x] Baseline saved to a file
- [x] Monitor a whole folder
- [x] Report modified, new and deleted files
- [ ] Timestamps and a log file
- [ ] Choose the folder from the command line
- [ ] Protect the baseline from tampering
- [ ] Automatic checks every few minutes
- [ ] Simple GUI
- [ ] Unit tests

## Author
Student project, built while learning Java and cybersecurity.