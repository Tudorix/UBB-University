(defun exista(L e)
    (cond
        ((null L) nil)
        ((equal (car L) e) t)
        (t (exista (cdr L) e))
    )
)

(defun diferenta(A B)
    (cond
        ((null A) nil)
        ((exista B (car A)) (diferenta (cdr A) B))
        (t (cons (car A) (diferenta (cdr A) B)))
    )
)