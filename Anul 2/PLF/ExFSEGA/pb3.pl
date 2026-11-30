% em()

em([],_,_,_,[]).

em([H|T],K,P,I,R):-
    K =:= I,
    P1 is P * 2,
    K1 is K + P1,
    I1 is I + 1,
    em(T,K1,P1,I1,R).

em([H|T],K,P,I,[H|R]):-
    K =\= I,
    I1 is I + 1,
    em(T,K,P,I1,R).

dup([],[]).

dup([H|T],[H,H|R]):-
    H mod 2 =:= 0,
    dup(T,R).

dup([H|T],[H|R]):-
    H mod 2 =\= 0,
    dup(T,R).

main(L,R):-
    em(L,1,1,1,R1),
    dup(R1,R).