# Substitution Cipher Cryptoanalysis (Hybrid: Code + Human Deductions)

This project helps crack a monoalphabetic substitution cipher by doing the “heavy lifting” with code
(frequency + short-word stats) and then finishing the last ambiguous letters with human-style deductions.

## Input format (IMPORTANT)
The ciphertext file must be **one word per line**.

Why: the program reads the file using `readLine()` and treats each line as a single “word” to count
1-letter, 2-letter, and 3-letter word frequencies. If you put multiple words on one line, the word-length
counts will be wrong.

Example (`ciphertext.txt`):


Only letters **A–Z** are counted (the program uppercases and ignores non-letters).

## What the code outputs
- Letter frequency (count + percentage) sorted from most common → least common
- Top 1-letter words
- Top 2-letter words
- Top 3-letter words

These outputs give “clues” to build an initial substitution key.

## How mapping works (frequency-based)
1) **Start with letter frequency**
   - The most frequent ciphertext letters are good candidates for common English letters like E, T, A, O, I, N, S, R, H.
   - This gives an initial guess for cipher → plain mappings.

2) **Use short common words to lock in key-value pairs**
   - 1-letter words usually map to **A** or **I**
   - Common 3-letter words (like **THE**, **AND**) help confirm multiple mappings at once
   - Common 2-letter words (like **TO**, **OF**, **IN**) help confirm vowels/consonants

3) **Iterate**
   - After a few solid mappings, partially-decoded words start to appear.
   - The code narrows the options, and human reasoning finishes the remaining ambiguous letters.

## Complexity
Let:
- **C** = total number of characters in the ciphertext file
- **U1, U2, U3** = number of unique 1/2/3-letter ciphertext “words”

**Time**
- Scan + counting: **O(C)**
- Sorting word maps: **O(U1 log U1 + U2 log U2 + U3 log U3)**
- Sorting letters is constant (26 letters): **O(1)**

**Space**
- Letter counts: **O(1)**
- HashMaps for short words: **O(U1 + U2 + U3)**

## Run
```bash
javac assign1.java
java assign1 ciphertext.txt
