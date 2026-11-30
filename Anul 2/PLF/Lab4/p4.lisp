; suma(L - lista)
; L - lista de elemente

(defun suma(L)
    (cond
        ((null L) 0)
        ((numberp (car L)) (+ (car L) (suma (cdr L))))
        (t (suma (cdr L)))
    )
)

#|

suma(l1..ln) = {
    0, daca n = 0
    l1 + suma(l2..ln), daca l1 e numar
    suma(l2..ln), altfel
}

 |#