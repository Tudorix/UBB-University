% em(L,A,B,Flag,Rez)

em([],_,_,_,[]).

em(V,_,_,2,V).

em([H|T],A,B,0,[H|Rez]):-
	write(4),
	H \= A,
	H \= B,
	em(T,A,B,0,Rez).

em([H|T],H,B,0,[H|Rez]):-
	write(1),
	em(T,H,B,1,Rez).

em([H|T],A,B,1,Rez):-
	H \= B,
	write(2),
	em(T,A,B,1,Rez).

em([H|T],A,B,1,[H|Rez]):-
	write(3),
	H == B,
	em(T,A,B,2,Rez).
