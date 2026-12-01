-- Correzioni esercizi


-- ex 1
SELECT s.matricola, p.nome, p.cognome
FROM Studente s, Persona p
WHERE s.cf = p.cf
WHERE p.cognome LIKE 'B%';

-- ex 2
SELECT codice, nome
FROM Modulo
WHERE ore > 50;

-- ex 3
SELECT *
FROM Persona
WHERE cognome LIKE '%i%';

-- ex 4
SELECT s.matricola, p.nome
FROM Studente s, Persona p
WHERE s.cf = p.cf;

-- ex 5
SELECT codice, nome
FROM Modulo
WHERE codice = 'DB01' OR codice = 'JAVA01';

-- ex 6
SELECT nome, COUNT(*)
FROM CorsoITS
GROUP BY nome;

-- ex 7
SELECT *
FROM Studente
WHERE corso_nome = 'Data Analyst'
ORDER BY matricola;

-- Parte 2
-- ex 1: 2 righe
-- ex 2: 5 righe
-- ex 3: 3 righe
-- ex 4: 1 riga
-- ex 5: UX Design
-- ex 6: 10
-- ex 7: 3

-- Attività 5

-- ex 1
SELECT codice
FROM Modulo 
WHERE codice IN ('DB01', 'JAVA01');

-- ex 2 -- Non produce i risultati corretti
SELECT matricola
FROM Studente
WHERE corso_nome LIKE 'Data Analyst'
ORDER BY matricola ASC
LIMIT 3;

-- ex 3 -- Non produce risultati
SELECT nome, cognome
FROM Persona
WHERE nome LIKE 'Luca' AND cognome LIKE 'Rossi';

-- ex 4
SELECT 
	c.nome AS corso, 
	COUNT(*) AS studenti
FROM Studente s, CorsoITS c
WHERE s.corso_nome = c.nome 
	AND s.corso_edizione = c.edizione
GROUP BY c.nome
HAVING c.nome = 'Data Analyst';

-- ex 5
SELECT 
	m.codice AS modulo,
	AVG(es.voto) AS media
FROM Modulo m, esame_superato es
WHERE es.modulo = m.codice
AND m.codice = 'DB01'
GROUP BY m.codice;

-- ex 6
SELECT nome AS "nome modulo", ore
FROM Modulo WHERE nome = 'Spring Boot';

-- ex 7
SELECT p.nome || ' ' || p.cognome AS "nome docente",
	dim.modulo AS modulo
FROM Persona p, Docente d, doc_insegna_modulo dim
WHERE p.cf = d.cf
AND dim.docente = d.cf
AND p.nome = 'Mario' AND p.cognome = 'Rossi'
AND dim.modulo = 'DB01';
