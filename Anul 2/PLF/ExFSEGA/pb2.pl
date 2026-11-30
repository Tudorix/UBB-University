

% app(L,V,R)

app([],V,V).

app([H|T],V,[H|R]):-
    app(T,V,R).

% em(L,C,E,V,R).

em([],_,_,_,[]).

em([H|T],H,V,K,C1):-
    app(V,[K],Inter),
    K1 is K + 1,
    em(T,H,V,K1,R),
    app(Inter,R,C1),
    write(C1).

em([H|T],E,V,K,[H|R]):-
    E \= H,
    em(T,E,V,K,R).

