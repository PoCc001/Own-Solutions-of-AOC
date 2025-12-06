let base_dir = "./";;   (* insert base directory for inputs *)

let get_input = fun name -> In_channel.input_lines (In_channel.open_text (base_dir ^ name ^ ".txt"))

let rec get_input_line input i = match input with
    | [] -> None
    | h::t -> if i = 0 then Some h else get_input_line t (i-1);;

let string_to_char_list s = List.rev (String.fold_left (fun acc c -> c::acc) [] s);;

let get_input_char_list input = List.flatten (List.map string_to_char_list input);;

let char_list_to_string l = List.fold_left (fun acc c -> acc^String.make 1 c) "" l;;

let split_list p l = let rec split_list_aux p l acc = match l with
    | [] -> [List.rev acc]
    | (h::t) -> if p h then (List.rev acc)::split_list_aux p t [] else split_list_aux p t (h::acc) in
    split_list_aux p l [];;

let rec all_list p l = match l with
    | [] -> true
    | (h::t) -> p h && all_list p t;;

let rec any_list p l = match l with
    | [] -> false
    | (h::t) -> p h || any_list p t;;

let rec transpose_list l = match l with
    | [] -> []
    | (h::t) -> let (h, r) = List.fold_left (fun (acc1, acc2) l -> match l with | [] -> (acc1, acc2) | h::t -> (h::acc1, t::acc2)) ([], []) (h::t) in
        (List.rev h)::transpose_list (List.rev r);;

let rec zip_lists l1 l2 = match l1 with
    | [] -> []
    | (h::t) -> (match l2 with
        | [] -> []
        | (h1::t1) -> (h, h1)::zip_lists t t1);;
