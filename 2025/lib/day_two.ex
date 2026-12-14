defmodule DayTwo do
  def part_one do
    prepare_input()
    |> Enum.flat_map(fn {range_start, range_end} -> Enum.to_list(range_start..range_end) end)
    |> Enum.filter(&is_id_invalid_part_one?/1)
    |> Enum.sum
  end

  def part_two do
    prepare_input()
    |> Enum.flat_map(fn {range_start, range_end} -> Enum.to_list(range_start..range_end) end)
    |> Enum.filter(&is_id_invalid_part_two?/1)
    |> Enum.sum
  end

  defp is_id_invalid_part_one?(id) do
    str_rep = Integer.to_string(id)
    length = String.length(str_rep)
    if (rem(length, 2) != 0) do
      false
    else
      {first, second} = String.split_at(str_rep, div(length, 2))
      first == second
    end
  end

  defp is_id_invalid_part_two?(id) do
    str_rep = Integer.to_string(id)
    length = String.length(str_rep)
    if (length == 1) do
      true
    else
      Enum.to_list(0..length-2)
      |> Enum.map(fn range ->
        substring = String.slice(str_rep, 0..range)
        String.split(str_rep, substring, trim: true) == []
      end)
      |> Enum.any?
    end
  end

  defp prepare_input do
    File.read!("input/day_two.txt")
    |> String.split(",")
    |> Enum.map(&String.trim/1)
    |> Enum.map(fn raw_range ->
      [range_start, range_end] = String.split(raw_range, "-")
      {String.to_integer(range_start), String.to_integer(range_end)}
    end)
  end
end
