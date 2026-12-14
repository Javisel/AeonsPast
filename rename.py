#!/usr/bin/env python3
"""
Case-insensitively rename any casing of 'mortal_retribution' -> 'mortal_retribution' in:
  - file/directory names
  - file contents
within a given directory (recursively).

Usage:
    python rename_mortal_retribution.py /path/to/dir
    python rename_mortal_retribution.py /path/to/dir --dry-run
    python rename_mortal_retribution.py /path/to/dir --contents-only
    python rename_mortal_retribution.py /path/to/dir --names-only
"""

import argparse
import os
import re
import sys
from pathlib import Path

OLD = "mortal_retribution"
NEW = "mortal_retribution"

# Case-insensitive pattern. re.escape guards against regex metacharacters.
PATTERN = re.compile(re.escape(OLD), re.IGNORECASE)

# File extensions we'll attempt to treat as text.
TEXT_EXTS = {
    ".txt", ".md", ".rst", ".py", ".js", ".ts", ".jsx", ".tsx",
    ".html", ".htm", ".css", ".scss", ".sass", ".less",
    ".json", ".yaml", ".yml", ".toml", ".ini", ".cfg", ".conf",
    ".xml", ".csv", ".tsv", ".log", ".sh", ".bash", ".zsh",
    ".c", ".h", ".cpp", ".hpp", ".cc", ".java", ".kt", ".go",
    ".rs", ".rb", ".php", ".pl", ".lua", ".sql", ".env",
    ".gitignore", ".gitattributes", ".dockerignore", ".editorconfig",
}


def is_probably_text(path: Path) -> bool:
    """Heuristic: known text extension, or small file with no NUL bytes."""
    if path.suffix.lower() in TEXT_EXTS:
        return True
    if path.name.lower() in TEXT_EXTS:
        return True
    try:
        with path.open("rb") as f:
            chunk = f.read(8192)
        return b"\x00" not in chunk
    except OSError:
        return False


def substitute(text: str) -> str:
    """Case-insensitive replace of OLD with NEW."""
    return PATTERN.sub(NEW, text)


def rename_contents(path: Path, dry_run: bool) -> bool:
    """Replace any casing of OLD with NEW in file contents. Returns True if changed."""
    if not is_probably_text(path):
        return False
    try:
        raw = path.read_bytes()
    except OSError as e:
        print(f"  ! could not read {path}: {e}")
        return False

    try:
        text = raw.decode("utf-8")
        encoding = "utf-8"
    except UnicodeDecodeError:
        try:
            text = raw.decode("latin-1")
            encoding = "latin-1"
        except UnicodeDecodeError:
            print(f"  ! skipping (undecodable): {path}")
            return False

    if not PATTERN.search(text):
        return False

    new_text = substitute(text)
    if new_text == text:
        return False

    print(f"  ~ content: {path}")
    if not dry_run:
        try:
            path.write_text(new_text, encoding=encoding)
        except OSError as e:
            print(f"  ! could not write {path}: {e}")
            return False
    return True


def rename_paths(root: Path, dry_run: bool) -> int:
    """
    Rename files/dirs bottom-up so we don't invalidate paths mid-walk.
    Returns number of renamed entries.
    """
    count = 0
    for dirpath, dirnames, filenames in os.walk(root, topdown=False):
        # Rename files
        for name in filenames:
            if PATTERN.search(name):
                src = Path(dirpath) / name
                dst = Path(dirpath) / substitute(name)
                print(f"  > file: {src}  ->  {dst.name}")
                if not dry_run:
                    try:
                        src.rename(dst)
                        count += 1
                    except OSError as e:
                        print(f"  ! could not rename {src}: {e}")
                else:
                    count += 1
        # Rename dirs
        for name in dirnames:
            if PATTERN.search(name):
                src = Path(dirpath) / name
                dst = Path(dirpath) / substitute(name)
                print(f"  > dir:  {src}  ->  {dst.name}")
                if not dry_run:
                    try:
                        src.rename(dst)
                        count += 1
                    except OSError as e:
                        print(f"  ! could not rename {src}: {e}")
                else:
                    count += 1
    return count


def main():
    ap = argparse.ArgumentParser(
        description=__doc__,
        formatter_class=argparse.RawDescriptionHelpFormatter,
    )
    ap.add_argument("directory", type=Path, help="Directory to process (recursively)")
    ap.add_argument("--dry-run", action="store_true",
                    help="Show what would change without modifying anything")
    ap.add_argument("--contents-only", action="store_true",
                    help="Only modify file contents, not names")
    ap.add_argument("--names-only", action="store_true",
                    help="Only rename files/dirs, not contents")
    args = ap.parse_args()

    root = args.directory.resolve()
    if not root.is_dir():
        print(f"error: not a directory: {root}", file=sys.stderr)
        sys.exit(1)

    if args.contents_only and args.names_only:
        print("error: --contents-only and --names-only are mutually exclusive",
              file=sys.stderr)
        sys.exit(1)

    do_contents = not args.names_only
    do_names = not args.contents_only

    mode = "DRY RUN" if args.dry_run else "LIVE"
    print(f"[{mode}] root: {root}")
    print(f"  replace (case-insensitive): {OLD!r} -> {NEW!r}\n")

    content_changes = 0
    if do_contents:
        print("-- file contents --")
        for path in root.rglob("*"):
            if path.is_file() and not path.is_symlink():
                if rename_contents(path, args.dry_run):
                    content_changes += 1
        print(f"  ({content_changes} file(s) "
              f"{'would be ' if args.dry_run else ''}updated)\n")

    name_changes = 0
    if do_names:
        print("-- file/dir names --")
        name_changes = rename_paths(root, args.dry_run)
        print(f"  ({name_changes} name(s) "
              f"{'would be ' if args.dry_run else ''}renamed)\n")

    print("done.")
    if args.dry_run:
        print("(re-run without --dry-run to apply changes)")


if __name__ == "__main__":
    main()
