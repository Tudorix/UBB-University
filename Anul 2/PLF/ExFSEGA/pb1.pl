% prim(N,K)

prim(N,N1):-
    N1 is N - 1,!.

prim(N,K):-
    N mod K =\= 0,
    K1 is K + 1,
    prim(N,K1).

mp(2):-!.
mp(N):-
    N > 1,
    prim(N,2).

% em(L,F,R)

em([],_,[]).

em([H1,H2],1,[]):-
    mp(H2).

em([H1,H2],1,[H2]):-
    \+ mp(H2).

em([H1,H2],0,[H1,H2]).

em([H1,H2|T],0,[H1|R]):-
    write('5'),
    mp(H1),
    \+ mp(H2),
    em([H2|T],0,R).

em([H1,H2|T],0,[H1|R]):-
    write('1'),
    \+ mp(H1),
    \+ mp(H2),
    em([H2|T],0,R).

em([H1,H2|T],0,R):-
    write('2'),
    mp(H1),
    mp(H2),
    em([H2|T],1,R).

em([H1,H2|T],1,R):-
    write('3'),
    mp(H1),
    \+ mp(H2),
    em([H2|T],0,R).

em([H1,H2|T],1,R):-
    write('6'),
    \+ mp(H1),
    mp(H2),
    em([H2|T],0,R).

em([H1,H2|T],0,[H1|R]):-
    write('7'),
    \+ mp(H1),
    mp(H2),
    em([H2|T],0,R).

em([H1,H2|T],1,R):-
    write('4'),
    mp(H1),
    mp(H2),
    em([H2|T],1,R).