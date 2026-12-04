# High scores

The application loads `highscores.txt` from its working directory when the
main menu opens, creating the file if needed. Each completed player is added to
the table for their match count. The three tables retain at most five entries
each. Scores are ordered from lowest to highest; an entry tied with the fifth
score does not displace an existing entry.

Scores use the gameModel's signed calculation. As requested, negative scores rank
above zero in the high-score tables. The current gameModel winner rule still uses
the highest score, so winning and leaderboard ordering are different.

`HighScoreEntry` holds the name and rounded score. `HighScoreTable` handles
ranking and file I/O separately from the gameModel model. The UTF-8 file contains
tab-separated match count, score and Base64-encoded UTF-8 name; encoding
preserves characters such as tabs and newlines in names. A qualifying update
is written to a temporary file before replacing the original.

Unreadable files and save failures are reported to the user. When individual
lines are malformed, valid scores can still be viewed, but saving is disabled
until the file is repaired, preventing accidental loss of unknown data. Restart
the application after repairing the file. The file is intended for use by one
application process at a time.
