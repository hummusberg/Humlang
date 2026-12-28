// Generated from src/main/java/Humlang/antlr/Humlang.g4 by ANTLR 4.9.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class HumlangLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.9.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PRINT=1, INT=2, BOOL=3, STRING=4, BOOL_LITERAL=5, STRING_LITERAL=6, INT_LITERAL=7, 
		WHITESPACE=8;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"Letter", "LetterOrDigit", "PRINT", "INT", "BOOL", "STRING", "BOOL_LITERAL", 
			"STRING_LITERAL", "INT_LITERAL", "WHITESPACE"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'print'", "'int'", "'bool'", "'string'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PRINT", "INT", "BOOL", "STRING", "BOOL_LITERAL", "STRING_LITERAL", 
			"INT_LITERAL", "WHITESPACE"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public HumlangLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Humlang.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2\nQ\b\1\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\3\2\3\2\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3\5\3\6\3\6\3"+
		"\6\3\6\3\6\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b"+
		"\3\b\5\b;\n\b\3\t\3\t\7\t?\n\t\f\t\16\tB\13\t\3\t\3\t\3\n\6\nG\n\n\r\n"+
		"\16\nH\3\13\6\13L\n\13\r\13\16\13M\3\13\3\13\2\2\f\3\2\5\2\7\3\t\4\13"+
		"\5\r\6\17\7\21\b\23\t\25\n\3\2\7\4\2C\\c|\6\2\62;C\\aac|\5\2\f\f\17\17"+
		"$$\3\2\62;\5\2\13\f\17\17\"\"\2R\2\7\3\2\2\2\2\t\3\2\2\2\2\13\3\2\2\2"+
		"\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2\2\2\25\3\2\2\2\3\27"+
		"\3\2\2\2\5\31\3\2\2\2\7\33\3\2\2\2\t!\3\2\2\2\13%\3\2\2\2\r*\3\2\2\2\17"+
		":\3\2\2\2\21<\3\2\2\2\23F\3\2\2\2\25K\3\2\2\2\27\30\t\2\2\2\30\4\3\2\2"+
		"\2\31\32\t\3\2\2\32\6\3\2\2\2\33\34\7r\2\2\34\35\7t\2\2\35\36\7k\2\2\36"+
		"\37\7p\2\2\37 \7v\2\2 \b\3\2\2\2!\"\7k\2\2\"#\7p\2\2#$\7v\2\2$\n\3\2\2"+
		"\2%&\7d\2\2&\'\7q\2\2\'(\7q\2\2()\7n\2\2)\f\3\2\2\2*+\7u\2\2+,\7v\2\2"+
		",-\7t\2\2-.\7k\2\2./\7p\2\2/\60\7i\2\2\60\16\3\2\2\2\61\62\7v\2\2\62\63"+
		"\7t\2\2\63\64\7w\2\2\64;\7g\2\2\65\66\7h\2\2\66\67\7c\2\2\678\7n\2\28"+
		"9\7u\2\29;\7g\2\2:\61\3\2\2\2:\65\3\2\2\2;\20\3\2\2\2<@\7$\2\2=?\n\4\2"+
		"\2>=\3\2\2\2?B\3\2\2\2@>\3\2\2\2@A\3\2\2\2AC\3\2\2\2B@\3\2\2\2CD\7$\2"+
		"\2D\22\3\2\2\2EG\t\5\2\2FE\3\2\2\2GH\3\2\2\2HF\3\2\2\2HI\3\2\2\2I\24\3"+
		"\2\2\2JL\t\6\2\2KJ\3\2\2\2LM\3\2\2\2MK\3\2\2\2MN\3\2\2\2NO\3\2\2\2OP\b"+
		"\13\2\2P\26\3\2\2\2\7\2:@HM\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}