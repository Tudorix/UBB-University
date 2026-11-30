; lungime(L - lista, c - element)
; L - lista de elemnte de numarat
; c - lungimea curenta
(defun lungime(L c)
    (cond 
        ((null L) c)
        (t (lungime (cdr L) (+ c 1)))
    )
)

; parc(L - lista)
; L - lista de parcurs
(defun parc(L)
    (cond
        ((null L) nil)
        ((atom (car L)) (parc (cdr L)))
        (t (append (main (car L)) (parc (cdr L))))
    )
)

; main(L - lista)
; L - lista de parcurs
(defun main(L)
    (cond
        ((null L) nil)
        ((= (mod (lungime L 0) 2) 0) (parc L))
        (t (cons (car L) (parc L)))
    )
)

#|
lungime(l1..ln,c)={
    c , daca n = 0
    lungime(l2..ln, c + 1), altfel
}

parc(l1..ln)={
    nil , daca n = 0
    parc(l2..ln), daca l1 e atom
    main(l1) + parc(l2..ln), altfel
}

main(l1..ln)={
    nil, daca n = 0
    parc(l1..ln), daca n e par
    l1 + parc(l2...ln), altfel
}
 |#