#!/opt/homebrew/bin/bash

if [[ -z "$1" ]]; then
  cat <<'EOT'
Usage: ./initDay.sh <day>

Provide the day as a lowercase word, spelled out (for example: one).
EOT
  exit 1
fi

day=$1

touch input/day_${day}_test.txt
touch input/day_${day}.txt
touch lib/day_${day}.ex


cat <<EOT >> lib/day_${day}.ex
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
