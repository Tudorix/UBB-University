% scad(L,Flag,Rez)

scad([0],1,[9]):-!.
scad([H],0,[H1]):-
	H > 0,
	H1 is H - 1,!.

scad([H|T],Flag1,[Z|Rez]):-
	scad(T,Flag,Rez),
	write(3),
	H > 0,
	Z is H - Flag,
	Flag1 is 0,!.

scad([H|T],Flag1,[Z|Rez]):-
	scad(T,Flag,Rez),
	write(1),
	H =:= 0,
	Flag =:= 1,
	Z = 9,
	Flag1 = 1.

scad([H|T],Flag1,[Z|Rez]):-
	scad(T,Flag,Rez),
	write(2),
	Flag =:= 0,
	Z = H,
	Flag1 is 0.

% ci(L,C,R)

ci([],C,C):-!.

ci([H|T],C,R):-
	H mod 2 =:= 1,
	C1 is C + 1,
	ci(T,C1,R).

ci([H|T],C,R):-
	H mod 2 =:= 0,
	ci(T,C,R).


% ez(L,R)

ez([],[]).
ez([H|T],[H|R]):-
	H =\= 0,
	ez(T,R).
ez([H|T],R):-
	H is 0,
	ez(T,R).
	
main(L,R):-
	scad(L,F,R1),
	ci(R1,0,Rez),
	Rez > 1,
	ez(R1,R).

main(L,R):-
	scad(L,F,R1),
	ci(R1,0,Rez),
	Rez =< 1,
	R = R1.

main(L,R):-
	scad(L,F,R1),
	R1 = [0],
	R = [0].




	scad(L,F,R1),
	R1 = [0],
	R = R1.
