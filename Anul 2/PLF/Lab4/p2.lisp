(defun invers(L)
    (cond
        ((null L) nil)
        ((atom (car L)) (append (invers (cdr L)) (list (car L))))
        (t (append (invers(cdr L)) (list (invers (car L)))))
    )
)