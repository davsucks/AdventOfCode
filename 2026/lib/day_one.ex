defmodule DayOne do
  def read_input(file) do
    File.read!("input/#{file}")
  end

  def read_test_input() do
    read_input("day_one_test.txt")
  end

  def read_full_input() do
    read_input("day_one.txt")
  end

  def parse_input(input_fn) do
    input_fn.()
    |> String.split("\n")
    |> Enum.filter(fn it -> String.length(it) != 0 end)
    |> Enum.map(&String.to_integer/1)
  end

  def to_occurrences(container_ids) do
    container_ids
    |> Enum.reduce(%{}, fn id, acc ->
      Map.update(acc, id, 0, &(&1 + 1))
    end)
  end

  def sort_by_occurrences(occurrences, order) do
    occurrences
    |> Enum.sort_by(fn {_key, val} -> val end, order)
  end

  def top(occurrences, top) do
    occurrences |> Enum.take(top)
  end

  def part_one do
    parse_input(&DayOne.read_full_input/0)
    |> to_occurrences()
    |> sort_by_occurrences(:desc)
    |> top(3)
    |> Enum.map(fn {key, _val} -> key end)
    |> Enum.reduce(1, &(&1 * &2))
  end

  def part_two do
    parse_input(&DayOne.read_full_input/0)
    |> to_occurrences()
    |> sort_by_occurrences(:asc)
    |> top(3)
    |> Enum.map(fn {key, _val} -> key end)
    |> Enum.reduce(1, &(&1 * &2))
  end
end
