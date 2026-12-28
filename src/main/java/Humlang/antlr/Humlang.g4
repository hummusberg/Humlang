grammar Humlang;

fragment Letter : [a-zA-Z];
fragment LetterOrDigit : [a-zA-Z0-9_];

prog
    : (statement NEWLINE)* EOF
    ;

statement
    : printStatement
    | variableDeclaration
    ;

printStatement
    : PRINT LPAREN expression RPAREN SEMICOLON
    ;

variableDeclaration
    : BOOL identifier EQUALS expression SEMICOLON
    | INT identifier EQUALS expression SEMICOLON
    | STRING identifier EQUALS expression SEMICOLON
    ;

expression
    : primary
    ;

primary
    : BOOL_LITERAL
    | STRING_LITERAL
    | INT_LITERAL
    | identifier
    ;


PRINT : 'print';
INT : 'int';
BOOL : 'bool';
STRING : 'string';

BOOL_LITERAL : 'true' | 'false';
STRING_LITERAL : '"' ~["\r\n]* '"';
INT_LITERAL : [0-9]+;

identifier : Letter LetterOrDigit*;

WHITESPACE : [ \t\r\n]+ -> skip;
