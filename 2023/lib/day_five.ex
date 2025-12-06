defmodule DayFive do
  defmodule Range do
    defstruct source: 0, destination: 0, length: 0
  end

  def part_one do
    parse_input(&parse_seeds_part_one/1) |> translate_seeds() |> Enum.min()
  end

  def part_two do
    parse_input(&parse_seeds_part_two/1) |> translate_seeds() |> Enum.min()
  end

  defp translate_seeds(data) do
    %{seeds: seeds} = data
    Enum.map(seeds, fn seed -> translate_seed(seed, data) end)
  end

  defp translate_seed(seed, %{
         seed_to_soil: seed_to_soil,
         soil_to_fertilizer: soil_to_fertilizer,
         fertilizer_to_water: fertilizer_to_water,
         water_to_light: water_to_light,
         light_to_temperature: light_to_temperature,
         temperature_to_humidity: temperature_to_humidity,
         humidity_to_location: humidity_to_location
       }) do
    [
      seed_to_soil,
      soil_to_fertilizer,
      fertilizer_to_water,
      water_to_light,
      light_to_temperature,
      temperature_to_humidity,
      humidity_to_location
    ]
    |> Enum.reduce(seed, fn map, source ->
      range =
        Enum.find(map, fn range ->
          range.source <= source && source < range.source + range.length
        end)

      if range == nil do
        source
      else
        range.destination + (source - range.source)
      end
    end)
  end

  defp parse_seeds_part_one(raw_seeds) do
    seeds = String.split(raw_seeds) |> Enum.drop(1) |> Enum.map(&String.to_integer/1)
    {:seeds, seeds}
  end

  defp parse_seeds_part_two(raw_seeds) do
    seeds =
      String.split(raw_seeds)
      |> Enum.drop(1)
      |> Enum.map(&String.to_integer/1)
      |> Enum.chunk_every(2)
      |> IO.inspect()
      |> Enum.flat_map(fn [range_start, range_length] ->
        Enum.to_list(range_start..(range_start + range_length - 1))
      end)

    {:seeds, seeds}
  end

  defp parse_map(map) do
    Enum.map(map, fn raw_range ->
      [destination, source, length] = String.split(raw_range) |> Enum.map(&String.to_integer/1)
      %DayFive.Range{source: source, destination: destination, length: length}
    end)
  end

  defp parse_chunk([first | rest], seed_parser) do
    cond do
      String.starts_with?(first, "seeds:") ->
        seed_parser.(first)

      first == "seed-to-soil map:" ->
        {:seed_to_soil, parse_map(rest)}

      first == "soil-to-fertilizer map:" ->
        {:soil_to_fertilizer, parse_map(rest)}

      first == "fertilizer-to-water map:" ->
        {:fertilizer_to_water, parse_map(rest)}

      first == "water-to-light map:" ->
        {:water_to_light, parse_map(rest)}

      first == "light-to-temperature map:" ->
        {:light_to_temperature, parse_map(rest)}

      first == "temperature-to-humidity map:" ->
        {:temperature_to_humidity, parse_map(rest)}

      first == "humidity-to-location map:" ->
        {:humidity_to_location, parse_map(rest)}

      true ->
        raise "couldn't find map!"
    end
  end

  defp parse_input(seed_parser) do
    File.read!("input/day_five.txt")
    |> String.split("\n")
    |> Enum.chunk_by(fn elem -> elem == "" end)
    |> Enum.filter(fn [first | _] -> first != "" end)
    |> Enum.reduce(Map.new(), fn line, acc ->
      {key, value} = parse_chunk(line, seed_parser)
      Map.put(acc, key, value)
    end)
  end
end
