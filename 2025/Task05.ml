open AOCUtils;;
open Big_int;;

let input = get_input "Input05";;

let ranges = let lists = List.map (fun s -> List.map int_of_string (String.split_on_char '-' s))
      (List.filter (fun s -> String.contains s '-') input) in
    List.map (fun l -> match l with | [] -> (-1, -1) | [x] -> (x, -1) | x::y::_ -> (x, y) ) lists;;

let ids = List.map int_of_string (List.filter (fun s -> not (String.contains s '-') && s <> "") input);;

let rec test_freshness id rs = match rs with
    | [] -> false
    | ((x, y)::t) -> (x <= id && id <= y) || test_freshness id t;;

let fresh = List.filter (fun id -> test_freshness id ranges) ids;;

let fresh_count = List.length fresh;;

let _ = Printf.printf "Part 1: %i\n" fresh_count;;

let distinct_ranges : (int * int) list = let combine_2_ranges (x1, y1) (x2, y2) = (min x1 x2, max y1 y2) in
    let ranges_overlap (x, y) r = test_freshness x [r] || test_freshness y [r] in
      let rec combine_with_ranges (x, y) ranges = match ranges with
        | [] -> [(x, y)]
        | ((a, b)::t) -> if ranges_overlap (x, y) (a, b) then
            combine_with_ranges (combine_2_ranges (x, y) (a, b)) t else (a, b)::combine_with_ranges (x, y) t in
          let range_count = List.length ranges in
            let rec repeat_function n f v = if n <= 0 then v else f (repeat_function (n - 1) f v) in
                repeat_function range_count (fun r -> match r with | [] -> [] | (h::t) -> combine_with_ranges h t) ranges;;

let fresh_count2 = List.fold_left (fun acc (x, y) -> succ_big_int (add_big_int acc (sub_big_int y x))) zero_big_int
  (List.map (fun (x, y) -> (big_int_of_int x, big_int_of_int y)) distinct_ranges);;

let _ = Printf.printf "Part 2: %s\n" (string_of_big_int fresh_count2);;