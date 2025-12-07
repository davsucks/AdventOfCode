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
    |> Enum.map_reduce({@dial_start, 0}, fn {dir, mag}, {dial, num_zeros} ->
      IO.puts("\n{#{dir}#{mag}, {#{dial}, #{num_zeros}}}")

      {new_dial, zero_count} =
        case dir do
          "R" ->
            temp = dial + mag
            remainder = rem(temp, @dial_size)
            IO.puts("Temp == #{temp}, remainder == #{remainder}")
            {remainder, div(temp, @dial_size)}

          "L" ->
            temp = dial - mag
            remainder = rem(temp, @dial_size)

            IO.puts("Temp == #{temp}, remainder == #{remainder}")

            new_dial =
              if temp < 0 do
                @dial_size + remainder
              else
                remainder
              end

            new_zero_count =
              abs(div(temp, @dial_size)) +
                if dial - remainder <= 0 && dial > 0 do
                  1
                else
                  0
                end

            {new_dial, new_zero_count}
        end

      IO.puts("New dial is #{new_dial}, zero_count is #{zero_count}")

      {new_dial, {new_dial, num_zeros + zero_count}}
    end)
    |> IO.inspect()
    |> then(fn {_, {_, num_zeros}} ->
      num_zeros
    end)
  end

  def part_two_brute_force do
    prepare_input()
    |> Enum.map_reduce({@dial_start}, fn {dir, mag}, {dial} ->
      intermediate_steps =
        case dir do
          "R" ->
            Enum.to_list(1..mag)
            |> Enum.map(fn offset ->
              rem(dial + offset, @dial_size)
            end)

          "L" ->
            Enum.to_list(1..mag)
            |> Enum.map(fn offset ->
              rem(dial - offset + @dial_size, @dial_size)
            end)
        end

      [final_elem] = Enum.take(intermediate_steps, -1)
      {intermediate_steps, {final_elem}}
    end)
    |> then(fn {intermediate_steps, _final_dial} -> intermediate_steps end)
    |> Enum.map(fn steps ->
      Enum.count(steps, fn it -> it == 0 end)
    end)
    |> Enum.sum()
  end

  defp prepare_input do
    Utils.parse_input("day_one.txt")
    |> Enum.map(fn raw_input ->
      {dir, raw_mag} = String.split_at(raw_input, 1)
      {dir, String.to_integer(raw_mag)}
    end)
  end
end
