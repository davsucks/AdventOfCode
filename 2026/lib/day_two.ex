defmodule DayTwo do
  def read_input(file) do
    File.read!("input/#{file}")
  end

  def read_test_input() do
    read_input("day_two_test.txt")
  end

  def read_full_input() do
    read_input("day_two.txt")
  end

  def calculate(program) do
    waypoints = "roygbv" |> String.graphemes()

    waypoint_index = fn waypoint ->
      Enum.find_index(waypoints, &(&1 == waypoint))
    end

    program
    |> Enum.reduce({"r", 0}, fn next_waypoint, {current_waypoint, acc} ->
      current_waypoint_index = waypoint_index.(current_waypoint)
      next_waypoint_index = waypoint_index.(next_waypoint)

      cond do
        current_waypoint == next_waypoint ->
          {next_waypoint, acc + 6}

        current_waypoint_index < next_waypoint_index ->
          {next_waypoint, acc + next_waypoint_index - current_waypoint_index}

        true ->
          {next_waypoint, acc + (6 - current_waypoint_index + next_waypoint_index)}
      end
    end)
  end

  def part_one do
    read_full_input()
    |> String.graphemes()
    |> calculate()
  end

  def part_two do
    ideal = "rvbgyo" |> String.graphemes()

    read_full_input()
    |> String.graphemes()
    |> Enum.sort_by(fn it ->
      Enum.find_index(ideal, &(&1 == it))
    end)
    |> calculate()
  end
end
