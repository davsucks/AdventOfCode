defmodule DayOne do
  @dial_size 100
  @dial_start 50

  def part_one do
    prepare_input()
    |> Enum.map_reduce(@dial_start, fn {dir, mag}, dial ->
      new_dial =
        case dir do
          "R" ->
            rem(dial + mag, @dial_size)

          "L" ->
            temp = rem(dial - mag, @dial_size)

            if temp < 0 do
              @dial_size + temp
            else
              temp
            end
        end

      {new_dial, new_dial}
    end)
    |> then(fn {dial_values, _} ->
      dial_values
    end)
    |> Enum.count(fn val -> val == 0 end)
  end

  def part_two do
    prepare_input()
    |> Enum.map_reduce(@dial_start, fn {dir, mag}, dial ->
      {new_dial, zero_count} =
        case dir do
          "R" ->
            temp = dial + mag
            remainder = rem(dial + mag, @dial_size)
            if (temp > 100) do
              remainder

            else
            end

          "L" ->
            temp = rem(dial - mag, @dial_size)

            if temp < 0 do
              @dial_size + temp
            else
              temp
            end
        end

      {new_dial, new_dial}
    end)
    |> then(fn {dial_values, _} ->
      dial_values
    end)
    |> Enum.count(fn val -> val == 0 end)
  end

  defp prepare_input do
    Utils.parse_input("day_one.txt")
    |> Enum.map(fn raw_input ->
      {dir, raw_mag} = String.split_at(raw_input, 1)
      {dir, String.to_integer(raw_mag)}
    end)
  end
end
