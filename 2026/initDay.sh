#!/usr/bin/bash

set -e

usage() {
  cat <<'EOT'
Usage: ./initDay.sh <day> (--kotlin | --elixir)

Provide the day as a lowercase word, spelled out (for example: one).
EOT
  exit 1
}

language=
day=

for arg in "$@"; do
  case "$arg" in
    --kotlin|--elixir)
      [[ -z "$language" ]] || usage
      language=$arg
      ;;
    *)
      [[ -z "$day" && "$arg" =~ ^[a-z]+$ ]] || usage
      day=$arg
      ;;
  esac
done

[[ -n "$language" && -n "$day" ]] || usage

if [[ "$language" == --kotlin ]]; then
  source_file="src/main/kotlin/Day${day^}.kt"
else
  source_file="lib/day_${day}.ex"
fi

if [[ -e "$source_file" ]]; then
  echo "Source file already exists: $source_file" >&2
  exit 1
fi

mkdir -p input "$(dirname "$source_file")"
touch "input/day_${day}_test.txt" "input/day_${day}.txt"

if [[ "$language" == --kotlin ]]; then
  cat <<EOT > "$source_file"
package org.example

import java.io.File

fun main() {
    Day${day^}.partOne()
    Day${day^}.partTwo()
}

object Day${day^} {
    fun readInput(file: String): List<String> =
        File("input/\$file").readLines().map { it.trim() }.filterNot { it.isBlank() }

    fun readTestInput(): List<String> = readInput("day_${day}_test.txt")

    fun readFullInput(): List<String> = readInput("day_${day}.txt")

    fun partOne() {
        TODO()
    }

    fun partTwo() {
        TODO()
    }
}
EOT
else
  cat <<EOT > "$source_file"
defmodule Day${day^} do
  def read_input(file) do
    File.read!("input/#{file}")
  end

  def read_test_input() do
    read_input("day_${day}_test.txt")
  end

  def read_full_input() do
    read_input("day_${day}.txt")
  end

  def part_one do
  end

  def part_two do
  end
end
EOT
fi
