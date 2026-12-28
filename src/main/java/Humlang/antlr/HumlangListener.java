// Generated from src/main/java/Humlang/antlr/Humlang.g4 by ANTLR 4.9.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HumlangParser}.
 */
public interface HumlangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HumlangParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(HumlangParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(HumlangParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link HumlangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(HumlangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(HumlangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HumlangParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void enterPrintStatement(HumlangParser.PrintStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void exitPrintStatement(HumlangParser.PrintStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HumlangParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(HumlangParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(HumlangParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link HumlangParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(HumlangParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(HumlangParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link HumlangParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(HumlangParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(HumlangParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link HumlangParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(HumlangParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link HumlangParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(HumlangParser.IdentifierContext ctx);
}