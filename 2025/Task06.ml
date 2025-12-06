open AOCUtils;;
open Big_int;;

let input = get_input "Input06";;

let lines = List.rev (List.map (fun s -> List.filter (fun n -> n <> "") (String.split_on_char ' ' s)) input);;

let operators = List.map (fun op -> if op = "+" then 0 else 1) (match lines with | [] -> [] | (h::_) -> h);;

let number_columns = List.map (fun l -> List.map big_int_of_string l) (transpose_list (List.tl lines));;

let sum = List.fold_left (fun acc n -> add_big_int acc n) zero_big_int
  (List.map (fun (op, l) -> if op = 0 then List.fold_left (fun acc n -> add_big_int acc n) zero_big_int l else
      List.fold_left (fun acc n -> mult_big_int acc n) unit_big_int l) (zip_lists operators number_columns));;

let _ = Printf.printf "Part 1: %s\n"  (string_of_big_int sum);;

let lines2 = List.rev (List.tl (List.rev input));;

let columns = List.map (fun l -> List.map (fun cl -> big_int_of_string (char_list_to_string cl)) l) (split_list (fun l -> l == [])
  (List.map (fun l -> List.filter (fun c -> c <> ' ') l) (transpose_list (List.map string_to_char_list lines2))));;

let sum2 = List.fold_left (fun acc n -> add_big_int acc n) zero_big_int
  (List.map (fun (op, l) -> if op = 0 then List.fold_left (fun acc n -> add_big_int acc n) zero_big_int l else
      List.fold_left (fun acc n -> mult_big_int acc n) unit_big_int l) (zip_lists operators columns));;

let _ = Printf.printf "Part 2: %s\n"  (string_of_big_int sum2);;