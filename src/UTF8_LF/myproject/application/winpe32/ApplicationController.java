package myproject.application.winpe32;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.PrintWriter;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

import java.util.ResourceBundle;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.beans.InvalidationListener;
import javafx.beans.Observable;

import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.TreeTableCell;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;

import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.scene.control.cell.TextFieldTreeTableCell;

import javafx.stage.Stage;
import javafx.stage.FileChooser;

import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.DefaultStringConverter;
import myproject.application.winpe32.BinTableRecord;
import myproject.application.winpe32.Section;
import myproject.application.winpe32.WinPE32TreeTableRecord;


public class ApplicationController implements Initializable {

	//FXML
	@FXML
	private MenuItem idFileOpen;

	@FXML
	private MenuItem idFileExport;

	@FXML
	private MenuItem idReadMe;

	@FXML
	private MenuItem idInputKey;

	@FXML
	private MenuItem idDarkMode;

	@FXML
	private TableView<BinTableRecord> idBinTable;

	@FXML
	private TableColumn<BinTableRecord, String> idBinLineNo;

	@FXML
	private TableColumn<BinTableRecord, String> idBin00;

	@FXML
	private TableColumn<BinTableRecord, String> idBin01;

	@FXML
	private TableColumn<BinTableRecord, String> idBin02;

	@FXML
	private TableColumn<BinTableRecord, String> idBin03;

	@FXML
	private TableColumn<BinTableRecord, String> idBin04;

	@FXML
	private TableColumn<BinTableRecord, String> idBin05;

	@FXML
	private TableColumn<BinTableRecord, String> idBin06;

	@FXML
	private TableColumn<BinTableRecord, String> idBin07;

	@FXML
	private TableColumn<BinTableRecord, String> idBin08;

	@FXML
	private TableColumn<BinTableRecord, String> idBin09;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0A;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0B;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0C;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0D;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0E;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0F;

	@FXML
	private TableColumn<BinTableRecord, String> idBinSpace;

	@FXML
	private TableColumn<BinTableRecord, String> idBin0;

	@FXML
	private TableColumn<BinTableRecord, String> idBin1;

	@FXML
	private TableColumn<BinTableRecord, String> idBin2;

	@FXML
	private TableColumn<BinTableRecord, String> idBin3;

	@FXML
	private TableColumn<BinTableRecord, String> idBin4;

	@FXML
	private TableColumn<BinTableRecord, String> idBin5;

	@FXML
	private TableColumn<BinTableRecord, String> idBin6;

	@FXML
	private TableColumn<BinTableRecord, String> idBin7;

	@FXML
	private TableColumn<BinTableRecord, String> idBin8;

	@FXML
	private TableColumn<BinTableRecord, String> idBin9;

	@FXML
	private TableColumn<BinTableRecord, String> idBinA;

	@FXML
	private TableColumn<BinTableRecord, String> idBinB;

	@FXML
	private TableColumn<BinTableRecord, String> idBinC;

	@FXML
	private TableColumn<BinTableRecord, String> idBinD;

	@FXML
	private TableColumn<BinTableRecord, String> idBinE;

	@FXML
	private TableColumn<BinTableRecord, String> idBinF;

	@FXML
	private Button idRerun;

	@FXML
	private Button idDump;

	@FXML
	private TextArea idConsole;

	@FXML
	private TreeTableView<WinPE32TreeTableRecord> idWinPE32TreeTableView;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnCheck;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnName;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnRaw;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnRVA;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnOffset;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnSize;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnValue;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnAnalysis;

	@FXML
	private TreeTableColumn<WinPE32TreeTableRecord, String> idWinPE32TreeTableColumnNotes;







	//
	private Stage stage;
	private FileChooser fileOpenChooser		= new FileChooser();
	private FileChooser fileExportChooser	= new FileChooser();

	private ObservableList<BinTableRecord> binTableRecordList = FXCollections.observableArrayList();
	private ObservableList<WinPE32TreeTableRecord> winPE32TreeTableRecordList = FXCollections.observableArrayList();

	private Boolean darkmode	= false;

	//root
	private String rootName		= "";
	private String rootRaw		= "00000000";
	private String rootOffset	= "00000000";
	private String rootSize		= "00000000";
	private String rootRVA		= "";
	private String rootValue	= "";
	private String rootAnalysis	= "";
	private String rootNotes	= "";
	private TreeItem<WinPE32TreeTableRecord> root;

	//notes
	//IMAGE_DOS_HEADER notes
	private String IMAGE_DOS_HEADERNotes	= "";
	private String e_magicNotes				= "";
	private String e_cblpNotes				= "";
	private String e_cpNotes				= "";
	private String e_crlcNotes				= "";
	private String e_charhdrNotes			= "";
	private String e_minallocNotes			= "";
	private String e_maxallocNotes			= "";
	private String e_ssNotes				= "";
	private String e_spNotes				= "";
	private String e_csumNotes				= "";
	private String e_ipNotes				= "";
	private String e_csNotes				= "";
	private String e_lfarlcNotes			= "";
	private String e_ovnoNotes				= "";
	private String e_resNotes				= "";
	private String e_oemidNotes				= "";
	private String e_oeminfoNotes			= "";
	private String e_res2Notes				= "";
	private String e_lfanewNotes			= "";

	//DOS_STUB notes
	private String DOS_STUBNotes			= "";

	//RICH_HEADER notes
	private String RICH_HEADERNotes						= "";
	private String RICH_HEADERDanS_IDNotes				= "";
	private String RICH_HEADERChecksum_PaddingNotes		= "";
	private String RICH_HEADERComp_IDNotes				= "";
	private String RICH_HEADERValueNotes				= "";
	private String RICH_HEADERCountNotes				= "";
	private String RICH_HEADERRich_IDNotes				= "";
	private String RICH_HEADERChecksumNotes				= "";

	//IMAGE_NT_HEADER notes
	private String IMAGE_NT_HEADERNotes			= "";
	private String SignatureNotes				= "";
	private String IMAGE_FILE_HEADERNotes		= "";
	private String IMAGE_OPTIONAL_HEADERNotes	= "";

	//IMAGE_FILE_HEADER notes
	private String MachineNotes					= "";
	private String NumberOfSectionsNotes		= "";
	private String TimeDataStampNotes			= "";
	private String PointerToSymbolTableNotes	= "";
	private String NumberOfSymbolsNotes			= "";
	private String SizeOfOptionalHeaderNotes	= "";
	private String CharacteristicsNotes			= "";

	//IMAGE_OPTIONAL_HEADER notes
	private String MagicNotes						= "";
	private String MajorLinkerVersionNotes			= "";
	private String MinorLinkerVersionNotes			= "";
	private String SizeOfCodeNotes					= "";
	private String SizeOfInitializedDataNotes		= "";
	private String SizeOfUninitializedDataNotes		= "";
	private String AddressOfEntryPointNotes			= "";
	private String BaseOfCodeNotes					= "";
	private String BaseOfDataNotes					= "";
	private String ImageBaseNotes					= "";
	private String SectionAlignmentNotes			= "";
	private String FileAlignmentNotes				= "";
	private String MajorOperatingSystemVersionNotes	= "";
	private String MinorOperatingSystemVersionNotes	= "";
	private String MajorImageVersionNotes			= "";
	private String MinorImageVersionNotes			= "";
	private String MajorSubSystemVersionNotes		= "";
	private String MinorSubSystemVersionNotes		= "";
	private String Win32VersionValueNotes			= "";
	private String SizeOfImageNotes					= "";
	private String SizeOfHeadersNotes				= "";
	private String CheckSumNotes					= "";
	private String SubsystemNotes					= "";
	private String DllCharacteristicsNotes			= "";
	private String SizeOfStackReserveNotes			= "";
	private String SizeOfStackCommitNotes			= "";
	private String SizeOfHeapReserveNotes			= "";
	private String SizeOfHeapCommitNotes			= "";
	private String LoaderFlagsNotes					= "";
	private String NumberOfRvaAndSizesNotes			= "";
	private String DataDirectoryNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_EXPORT notes
	private String IMAGE_DIRECTORY_ENTRY_EXPORTNotes				= "";
	private String IMAGE_DIRECTORY_ENTRY_EXPORTVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_EXPORTSizeNotes			= "";

	//IMAGE_DIRECTORY_ENTRY_IMPORT notes
	private String IMAGE_DIRECTORY_ENTRY_IMPORTNotes				= "";
	private String IMAGE_DIRECTORY_ENTRY_IMPORTVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_IMPORTSizeNotes			= "";

	//IMAGE_DIRECTORY_ENTRY_RESOURCE notes
	private String IMAGE_DIRECTORY_ENTRY_RESOURCENotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_RESOURCEVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_RESOURCESizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_EXCEPTION notes
	private String IMAGE_DIRECTORY_ENTRY_EXCEPTIONNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_EXCEPTIONVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_EXCEPTIONSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_SECURITY notes
	private String IMAGE_DIRECTORY_ENTRY_SECURITYNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_SECURITYVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_SECURITYSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_BASERELOC notes
	private String IMAGE_DIRECTORY_ENTRY_BASERELOCNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_BASERELOCVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_BASERELOCSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_DEBUG notes
	private String IMAGE_DIRECTORY_ENTRY_DEBUGNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_DEBUGVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_DEBUGSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_ARCHITECTURE notes
	private String IMAGE_DIRECTORY_ENTRY_ARCHITECTURENotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_ARCHITECTUREVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_ARCHITECTURESizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_GLOBALPTR notes
	private String IMAGE_DIRECTORY_ENTRY_GLOBALPTRNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_GLOBALPTRVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_GLOBALPTRSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_TLS notes
	private String IMAGE_DIRECTORY_ENTRY_TLSNotes				= "";
	private String IMAGE_DIRECTORY_ENTRY_TLSVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_TLSSizeNotes			= "";

	//IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG notes
	private String IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGNotes				= "";
	private String IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGSizeNotes			= "";

	//IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT notes
	private String IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_IAT notes
	private String IMAGE_DIRECTORY_ENTRY_IATNotes				= "";
	private String IMAGE_DIRECTORY_ENTRY_IATVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_IATSizeNotes			= "";

	//IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT notes
	private String IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTNotes					= "";
	private String IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTSizeNotes				= "";

	//IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR notes
	private String IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORNotes				= "";
	private String IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORVirtualAddressNotes	= "";
	private String IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORSizeNotes			= "";

	//IMAGE_SECTION_HEADER notes
	private String IMAGE_SECTION_HEADERNotes						= "";
	private String IMAGE_SECTION_HEADERNameNotes					= "";
	private String IMAGE_SECTION_HEADERVirtualSizeNotes				= "";
	private String IMAGE_SECTION_HEADERVirtualAddressNotes			= "";
	private String IMAGE_SECTION_HEADERSizeOfRawDataNotes			= "";
	private String IMAGE_SECTION_HEADERPointerToRawDataNotes		= "";
	private String IMAGE_SECTION_HEADERPointerToRelocationsNotes	= "";
	private String IMAGE_SECTION_HEADERPointerToLinenumbersNotes	= "";
	private String IMAGE_SECTION_HEADERNumberOfRelocationsNotes		= "";
	private String IMAGE_SECTION_HEADERNumberOfLinenumbersNotes		= "";
	private String IMAGE_SECTION_HEADERCharacteristicsNotes			= "";

	//SECTION_DATA notes
	private String SECTION_DATANotes								= "";

	//RPC_CLIENT_INTERFACE notes
	private String RPC_CLIENT_INTERFACENotes							= "";
	private String RPC_CLIENT_INTERFACE_LengthNotes						= "";
	private String RPC_CLIENT_INTERFACE_InterfaceIdNotes				= "";
	private String RPC_CLIENT_INTERFACE_TransferSyntaxNotes				= "";
	private String RPC_CLIENT_INTERFACE_Padding1Notes					= "";
	private String RPC_CLIENT_INTERFACE_DispatchTableNotes				= "";
	private String RPC_CLIENT_INTERFACE_RpcProtseqEndpointCountNotes	= "";
	private String RPC_CLIENT_INTERFACE_RpcProtseqEndpointNotes			= "";
	private String RPC_CLIENT_INTERFACE_DefaultManagerEpvNotes			= "";
	private String RPC_CLIENT_INTERFACE_InterpreterInfoNotes			= "";
	private String RPC_CLIENT_INTERFACE_FlagsNotes						= "";
	private String RPC_CLIENT_INTERFACE_Padding2Notes					= "";

	//RPC_SERVER_INTERFACE notes
	private String RPC_SERVER_INTERFACENotes							= "";
	private String RPC_SERVER_INTERFACE_LengthNotes						= "";
	private String RPC_SERVER_INTERFACE_InterfaceIdNotes				= "";
	private String RPC_SERVER_INTERFACE_TransferSyntaxNotes				= "";
	private String RPC_SERVER_INTERFACE_Padding1Notes					= "";
	private String RPC_SERVER_INTERFACE_DispatchTableNotes				= "";
	private String RPC_SERVER_INTERFACE_RpcProtseqEndpointCountNotes	= "";
	private String RPC_SERVER_INTERFACE_RpcProtseqEndpointNotes			= "";
	private String RPC_SERVER_INTERFACE_DefaultManagerEpvNotes			= "";
	private String RPC_SERVER_INTERFACE_InterpreterInfoNotes			= "";
	private String RPC_SERVER_INTERFACE_FlagsNotes						= "";
	private String RPC_SERVER_INTERFACE_Padding2Notes					= "";

	//RPC_SYNTAX_IDENTIFIER notes
	private String RPC_SYNTAX_IDENTIFIERNotes								= "";
	private String RPC_SYNTAX_IDENTIFIER_SyntaxGUIDNotes					= "";
	private String RPC_SYNTAX_IDENTIFIER_SyntaxVersion_MajorVersionNotes	= "";
	private String RPC_SYNTAX_IDENTIFIER_SyntaxVersion_MinorVersionNotes	= "";

	//RPC_DISPATCH_TABLE notes
	private String RPC_DISPATCH_TABLENotes							= "";
	private String RPC_DISPATCH_TABLE_DispatchTableCountNotes		= "";
	private String RPC_DISPATCH_TABLE_PaddingNotes					= "";
	private String RPC_DISPATCH_TABLE_DispatchTableNotes			= "";
	private String RPC_DISPATCH_TABLE_ReservedNotes					= "";

	//RPC_DISPATCH_FUNCTION notes
	private String RPC_DISPATCH_FUNCTIONNotes						= "";

	//MIDL_STUBLESS_PROXY_INFO notes
	private String MIDL_STUBLESS_PROXY_INFONotes					= "";
	private String MIDL_STUBLESS_PROXY_INFO_pStubDescNotes			= "";
	private String MIDL_STUBLESS_PROXY_INFO_ProcFormatStringNotes	= "";
	private String MIDL_STUBLESS_PROXY_INFO_FormatStringOffsetNotes	= "";
	private String MIDL_STUBLESS_PROXY_INFO_FormatInfoRefNotes		= "";
	private String MIDL_STUBLESS_PROXY_INFO_pTransferSyntaxNotes	= "";
	private String MIDL_STUBLESS_PROXY_INFO_nCountNotes				= "";
	private String MIDL_STUBLESS_PROXY_INFO_pSyntaxInfoNotes		= "";

	//MIDL_SERVER_INFO notes
	private String MIDL_SERVER_INFONotes							= "";
	private String MIDL_SERVER_INFO_pStubDescNotes					= "";
	private String MIDL_SERVER_INFO_DispatchTableNotes				= "";
	private String MIDL_SERVER_INFO_ProcStringNotes					= "";
	private String MIDL_SERVER_INFO_FmtStringOffsetNotes			= "";
	private String MIDL_SERVER_INFO_FormatInfoRefNotes				= "";
	private String MIDL_SERVER_INFO_ThunkTableNotes					= "";
	private String MIDL_SERVER_INFO_pTransferSyntaxNotes			= "";
	private String MIDL_SERVER_INFO_nCountNotes						= "";
	private String MIDL_SERVER_INFO_pSyntaxInfoNotes				= "";

	//MIDL_STUB_DESC notes
	private String MIDL_STUB_DESCNotes													= "";
	private String MIDL_STUB_DESC_RpcInterfaceInformationNotes							= "";
	private String MIDL_STUB_DESC_pfnAllocateNotes										= "";
	private String MIDL_STUB_DESC_pfnFreeNotes											= "";
	private String MIDL_STUB_DESC_pAutoHandle_pPrimitiveHandle_pGenericBindingInfoNotes	= "";
	private String MIDL_STUB_DESC_apfnNdrRundownRoutinesNotes							= "";
	private String MIDL_STUB_DESC_aGenericBindingRoutinePairsNotes						= "";
	private String MIDL_STUB_DESC_apfnExprEvalNotes										= "";
	private String MIDL_STUB_DESC_aXmitQuintupleNotes									= "";
	private String MIDL_STUB_DESC_pFormatTypesNotes										= "";
	private String MIDL_STUB_DESC_fCheckBoundsNotes										= "";
	private String MIDL_STUB_DESC_VersionNotes											= "";
	private String MIDL_STUB_DESC_pMallocFreeStructNotes								= "";
	private String MIDL_STUB_DESC_MIDLVersionNotes										= "";
	private String MIDL_STUB_DESC_PaddingNotes											= "";
	private String MIDL_STUB_DESC_CommFaultOffsetsNotes									= "";
	private String MIDL_STUB_DESC_aUserMarshalQuadrupleNotes							= "";
	private String MIDL_STUB_DESC_NotifyRoutineTableNotes								= "";
	private String MIDL_STUB_DESC_mFlagsNotes											= "";
	private String MIDL_STUB_DESC_CsRoutineTablesNotes									= "";
	private String MIDL_STUB_DESC_ProxyServerInfoNotes									= "";
	private String MIDL_STUB_DESC_pExprInfoNotes										= "";

	//SERVER_ROUTINE notes
	private String SERVER_ROUTINENotes								= "";

	//MIDL_PROC_FORMAT_STRING notes
	private String MIDL_PROC_FORMAT_STRINGNotes						= "";
	private String MIDL_PROC_FORMAT_STRING_PadNotes					= "";
	private String MIDL_PROC_FORMAT_STRING_FormatNotes				= "";

	//FmtStringOffsetTable notes
	private String FmtStringOffsetTableNotes						= "";

	//MIDL_TYPE_FORMAT_STRING notes
	private String MIDL_TYPE_FORMAT_STRINGNotes						= "";
	private String MIDL_TYPE_FORMAT_STRING_PadNotes					= "";
	private String MIDL_TYPE_FORMAT_STRING_FormatNotes				= "";

	//FormatInfoRef notes
	private String FormatInfoRefNotes								= "";

	//NDR64_PROC_FORMAT notes
	private String NDR64_PROC_FORMATNotes							= "";
	private String NDR64_PROC_FORMAT_FlagsNotes						= "";
	private String NDR64_PROC_FORMAT_StackSizeNotes					= "";
	private String NDR64_PROC_FORMAT_ConstantClientBufferSizeNotes	= "";
	private String NDR64_PROC_FORMAT_ConstantServerBufferSizeNotes	= "";
	private String NDR64_PROC_FORMAT_RpcFlagsNotes					= "";
	private String NDR64_PROC_FORMAT_FloatDoubleMaskNotes			= "";
	private String NDR64_PROC_FORMAT_NumberOfParamsNotes			= "";
	private String NDR64_PROC_FORMAT_ExtensionSizeNotes				= "";

	//NDR64_BIND_AND_NOTIFY_EXTENSION notes
	private String NDR64_BIND_AND_NOTIFY_EXTENSIONNotes				= "";
	private String NDR64_BIND_AND_NOTIFY_EXTENSION_BindingNotes		= "";
	private String NDR64_BIND_AND_NOTIFY_EXTENSION_NotifyIndexNotes	= "";

	//NDR64_BIND_CONTEXT notes
	private String NDR64_BIND_CONTEXTNotes							= "";
	private String NDR64_BIND_CONTEXT_HandleTypeNotes				= "";
	private String NDR64_BIND_CONTEXT_FlagsNotes					= "";
	private String NDR64_BIND_CONTEXT_StackOffsetNotes				= "";
	private String NDR64_BIND_CONTEXT_RoutineIndexNotes				= "";
	private String NDR64_BIND_CONTEXT_OrdinalNotes					= "";

	//NDR64_PARAM_FORMAT notes
	private String NDR64_PARAM_FORMATNotes							= "";
	private String NDR64_PARAM_FORMAT_TypeNotes						= "";
	private String NDR64_PARAM_FORMAT_AttributesNotes				= "";
	private String NDR64_PARAM_FORMAT_ReservedNotes					= "";
	private String NDR64_PARAM_FORMAT_StackOffsetNotes				= "";

	//MIDL_SYNTAX_INFO notes
	private String MIDL_SYNTAX_INFONotes							= "";
	private String MIDL_SYNTAX_INFO_PaddingNotes					= "";
	private String MIDL_SYNTAX_INFO_TransferSyntaxNotes				= "";
	private String MIDL_SYNTAX_INFO_DispatchTableNotes				= "";
	private String MIDL_SYNTAX_INFO_ProcStringNotes					= "";
	private String MIDL_SYNTAX_INFO_FmtStringOffsetNotes			= "";
	private String MIDL_SYNTAX_INFO_FormatInfoRefNotes				= "";
	private String MIDL_SYNTAX_INFO_TypeStringNotes					= "";
	private String MIDL_SYNTAX_INFO_aUserMarshalQuadrupleNotes		= "";
	private String MIDL_SYNTAX_INFO_pMethodPropertiesNotes			= "";
	private String MIDL_SYNTAX_INFO_pReserved2Notes					= "";

	//MIDL_METHOD_PROPERTY	notes
	private String MIDL_METHOD_PROPERTYNotes						= "";
	private String MIDL_METHOD_PROPERTY_IdNotes						= "";
	private String MIDL_METHOD_PROPERTY_PaddingNotes				= "";
	private String MIDL_METHOD_PROPERTY_ValueNotes					= "";

	//MIDL_METHOD_PROPERTY_MAP notes
	private String MIDL_METHOD_PROPERTY_MAPNotes					= "";
	private String MIDL_METHOD_PROPERTY_MAP_CountNotes				= "";
	private String MIDL_METHOD_PROPERTY_MAP_PaddingNotes			= "";
	private String MIDL_METHOD_PROPERTY_MAP_PropertiesNotes			= "";

	//MIDL_INTERFACE_METHOD_PROPERTIES notes
	private String MIDL_INTERFACE_METHOD_PROPERTIESNotes					= "";
	private String MIDL_INTERFACE_METHOD_PROPERTIES_MethodCountNotes		= "";
	private String MIDL_INTERFACE_METHOD_PROPERTIES_PaddingNotes			= "";
	private String MIDL_INTERFACE_METHOD_PROPERTIES_MethodPropertiesNotes	= "";

	//REMAINING_DATA notes
	private String REMAINING_DATANotes								= "";

	//IMAGE_EXPORT_DIRECTORY notes
	private String IMAGE_EXPORT_DIRECTORYNotes						= "";
	private String IMAGE_EXPORT_DIRECTORYCharacteristicsNotes		= "";
	private String IMAGE_EXPORT_DIRECTORYTimeDateStampNotes			= "";
	private String IMAGE_EXPORT_DIRECTORYMajorVersionNotes			= "";
	private String IMAGE_EXPORT_DIRECTORYMinorVersionNotes			= "";
	private String IMAGE_EXPORT_DIRECTORYNameNotes					= "";
	private String IMAGE_EXPORT_DIRECTORYBaseNotes					= "";
	private String IMAGE_EXPORT_DIRECTORYNumberOfFunctionsNotes		= "";
	private String IMAGE_EXPORT_DIRECTORYNumberOfNamesNotes			= "";
	private String IMAGE_EXPORT_DIRECTORYAddressOfFunctionsNotes	= "";
	private String IMAGE_EXPORT_DIRECTORYAddressOfNamesNotes		= "";
	private String IMAGE_EXPORT_DIRECTORYAddressOfNameOrdinalsNotes	= "";

	//EXPORT_ADDRESS_TABLE notes
	private String EXPORT_ADDRESS_TABLENotes						= "";
	private String EXPORT_ADDRESS_TABLEAddressOfFunctionNotes		= "";

	//EXPORT_NAME_POINTER_TABLE notes
	private String EXPORT_NAME_POINTER_TABLENotes					= "";
	private String EXPORT_NAME_POINTER_TABLEAddressOfNamesNotes		= "";

	//EXPORT_ORDINAL_TABLE notes
	private String EXPORT_ORDINAL_TABLENotes						= "";
	private String EXPORT_ORDINAL_TABLEOrdinalsNotes				= "";

	//EXPORT_SYMBOL	notes
	private String EXPORT_ADDRESS_TABLEExportSymbolRVANotes		= "";
	private String EXPORT_ADDRESS_TABLEOrdinalNotes				= "";
	private String EXPORT_ADDRESS_TABLEExportSymbolNameNotes	= "";
	private String EXPORT_ADDRESS_TABLEForwardedToNotes			= "";

	//IMAGE_IMPORT_DESCRIPTOR notes
	private String IMAGE_IMPORT_DESCRIPTORNotes	= "";
	private String IMAGE_IMPORT_DESCRIPTOROriginalFirstThunkNotes	= "";
	private String IMAGE_IMPORT_DESCRIPTORTimeDateStampNotes		= "";
	private String IMAGE_IMPORT_DESCRIPTORForwarderChainNotes		= "";
	private String IMAGE_IMPORT_DESCRIPTORNameNotes					= "";
	private String IMAGE_IMPORT_DESCRIPTORFirstThunkNotes			= "";
	private String IMPORTDllNameNotes								= "";

	//IMPORT_NAME_TABLE notes
	private String IMPORT_NAME_TABLENotes							= "";
	private String IMPORT_NAME_TABLEOrdinalNotes					= "";
	private String IMPORT_NAME_TABLEAddressOfDataNotes				= "";

	//IMAGE_IMPORT_BY_NAME notes
	private String IMAGE_IMPORT_BY_NAMENotes						= "";
	private String IMAGE_IMPORT_BY_NAMEHintNotes					= "";
	private String IMAGE_IMPORT_BY_NAMENAMENotes					= "";

	//IMPORT_ADDRESS_TABLE notes
	private String IMPORT_ADDRESS_TABLENotes						= "";
	private String IMPORT_ADDRESS_TABLEOrdinalNotes					= "";
	private String IMPORT_ADDRESS_TABLEAddressOfDataNotes			= "";

	//IMAGE_RESOURCE_DIRECTORY notes
	private String IMAGE_RESOURCE_DIRECTORYNotes					= "";
	private String IMAGE_RESOURCE_DIRECTORYCharacteristicsNotes		= "";
	private String IMAGE_RESOURCE_DIRECTORYTimeDateStampNotes		= "";
	private String IMAGE_RESOURCE_DIRECTORYMajorVersionNotes		= "";
	private String IMAGE_RESOURCE_DIRECTORYMinorVersionNotes		= "";
	private String IMAGE_RESOURCE_DIRECTORYNumberOfNameEntriesNotes	= "";
	private String IMAGE_RESOURCE_DIRECTORYNumberOfIdEntriesNotes	= "";

	//RESOURCE_DIRECTORY_ENTRY notes
	private String RESOURCE_DIRECTORY_ENTRYNotes					= "";
	private String RESOURCE_DIRECTORY_ENTRYNameOffsetNotes			= "";
	private String RESOURCE_DIRECTORY_ENTRYIDNotes					= "";
	private String RESOURCE_DIRECTORY_ENTRYDataEntryOffsetNotes		= "";
	private String RESOURCE_DIRECTORY_ENTRYSubdirectoryOffsetNotes	= "";

	//RESOURCE_DIRECTRY_STRING notes
	private String RESOURCE_DIRECTRY_STRINGNotes					= "";
	private String RESOURCE_DIRECTRY_STRINGLengthNotes				= "";
	private String RESOURCE_DIRECTRY_STRINGUnicodeStringNotes		= "";

	//RESOURCE_DATA_ENTRY notes
	private String RESOURCE_DATA_ENTRYNotes							= "";
	private String RESOURCE_DATA_ENTRYDataRVANotes					= "";
	private String RESOURCE_DATA_ENTRYSizeNotes						= "";
	private String RESOURCE_DATA_ENTRYCodePageNotes					= "";
	private String RESOURCE_DATA_ENTRYReservedNotes					= "";
	private String RESOURCE_DATANotes								= "";

	//FUNCTION_TABLE_ENTRY notes
	private String FUNCTION_TABLE_ENTRY_MIPS32Notes					= "";
	private String FUNCTION_TABLE_ENTRY_MIPS32BeginAddressNotes		= "";
	private String FUNCTION_TABLE_ENTRY_MIPS32EndAddressNotes		= "";
	private String FUNCTION_TABLE_ENTRY_MIPS32ExceptionHandlerNotes	= "";
	private String FUNCTION_TABLE_ENTRY_MIPS32HandlerDataNotes		= "";
	private String FUNCTION_TABLE_ENTRY_MIPS32PrologEndAddressNotes	= "";
	private String FUNCTION_TABLE_ENTRY_CENotes						= "";
	private String FUNCTION_TABLE_ENTRY_CEBeginAddressNotes			= "";
	private String FUNCTION_TABLE_ENTRY_CEPrologLengthNotes			= "";
	private String FUNCTION_TABLE_ENTRY_CEFunctionLengthNotes		= "";
	private String FUNCTION_TABLE_ENTRY_CEbitFlagNotes				= "";
	private String FUNCTION_TABLE_ENTRY_CEExceptionFlagNotes		= "";
	private String FUNCTION_TABLE_ENTRY_x64Notes					= "";
	private String FUNCTION_TABLE_ENTRY_x64BeginAddressNotes		= "";
	private String FUNCTION_TABLE_ENTRY_x64EndAddressNotes			= "";
	private String FUNCTION_TABLE_ENTRY_x64UnwindInformationNotes	= "";
	private String FUNCTION_TABLE_ENTRY_ARMV7Notes					= "";
	private String FUNCTION_TABLE_ENTRY_ARMV7BeginAddressNotes		= "";
	private String FUNCTION_TABLE_ENTRY_ARMV7UnwindInformationNotes	= "";

	//UNWIND_INFO
	private String UNWIND_INFONotes									= "";
	private String UNWIND_INFOVersionNotes							= "";
	private String UNWIND_INFOFlagsNotes							= "";
	private String UNWIND_INFOSizeOfPrologNotes						= "";
	private String UNWIND_INFOCountOfUnwindCodesNotes				= "";
	private String UNWIND_INFOFrameRegisterNotes					= "";
	private String UNWIND_INFOFrameRegisterOffsetScaledNotes		= "";

	//UNWIND_CODE
	private String UNWIND_CODENotes									= "";
	private String UNWIND_CODEOffsetInPrologNotes					= "";
	private String UNWIND_CODEUnwindOperationCodeNotes				= "";
	private String UNWIND_CODEOperationInfoNotes					= "";
	private String UNWIND_CODESlot1Notes							= "";
	private String UNWIND_CODESlot2Notes							= "";
	private String UNWIND_CODESlot1_2Notes							= "";

	//Exception_Handler
	private String Exception_HandlerNotes								= "";
	private String Exception_HandlerAddressOfExceptionHandlerNotes		= "";
	private String Exception_HandlerLanguageSpecificHandlerDataNotes	= "";

	//Chained_Unwind_Info
	private String Chained_Unwind_InfoNotes							= "";
	private String Chained_Unwind_InfoFunctionStartAddressNotes		= "";
	private String Chained_Unwind_InfoFunctionEndAddressNotes		= "";
	private String Chained_Unwind_InfoUnwindInfoAddressNotes		= "";


	//ATTRIBUTE_CERTIFICATE_ENTRY notes
	private String ATTRIBUTE_CERTIFICATE_ENTRYNotes					= "";
	private String ATTRIBUTE_CERTIFICATE_ENTRYdwLengthNotes			= "";
	private String ATTRIBUTE_CERTIFICATE_ENTRYwRevisionNotes		= "";
	private String ATTRIBUTE_CERTIFICATE_ENTRYwCertificateTypeNotes	= "";
	private String ATTRIBUTE_CERTIFICATE_ENTRYbCertificateNotes		= "";

	//IMAGE_BASE_RELOCATION notes
	private String IMAGE_BASE_RELOCATIONNotes						= "";

	//BASE_RELOCATION_BLOCK notes
	private String BASE_RELOCATION_BLOCKNotes						= "";
	private String BASE_RELOCATION_BLOCKVirtualAddressNotes			= "";
	private String BASE_RELOCATION_BLOCKSizeOfBlockNotes			= "";
	private String BASE_RELOCATION_BLOCKTypeOffsetNotes				= "";

	//DEBUG_DIRECTRY_ENTRY notes
	private String IMAGE_DEBUG_DIRECTRYNotes						= "";
	private String DEBUG_DIRECTRY_ENTRYCharacteristicsNotes			= "";
	private String DEBUG_DIRECTRY_ENTRYTimeDateStampNotes			= "";
	private String DEBUG_DIRECTRY_ENTRYMajorVersionNotes			= "";
	private String DEBUG_DIRECTRY_ENTRYMinorVersionNotes			= "";
	private String DEBUG_DIRECTRY_ENTRYTypeNotes					= "";
	private String DEBUG_DIRECTRY_ENTRYSizeOfDataNotes				= "";
	private String DEBUG_DIRECTRY_ENTRYAddressOfRawDataNotes		= "";
	private String DEBUG_DIRECTRY_ENTRYPointerToRawDataNotes		= "";

	//DEBUG_DATA notes
	private String DEBUG_DATANotes									= "";

	//IMAGE_TLS_DIRECTORY notes
	private String IMAGE_TLS_DIRECTORYNotes							= "";
	private String IMAGE_TLS_DIRECTORYStartAddressOfRawDataNotes	= "";
	private String IMAGE_TLS_DIRECTORYEndAddressOfRawDataNotes		= "";
	private String IMAGE_TLS_DIRECTORYAddressOfIndexNotes			= "";
	private String IMAGE_TLS_DIRECTORYAddressOfCallBacksNotes		= "";
	private String IMAGE_TLS_DIRECTORYSizeOfZeroFillNotes			= "";
	private String IMAGE_TLS_DIRECTORYCharacteristicsNotes			= "";

	//IMAGE_LOAD_CONFIG_DIRECTORY notes
	private String IMAGE_LOAD_CONFIG_DIRECTORYNotes									= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYCharacteristicsNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYTimeDateStampNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYMajorVersionNotes						= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYMinorVersionNotes						= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGlobalFlagsClearNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGlobalFlagsSetNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYCriticalSectionDefaultTimeoutNotes	= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYDecommitFreeBloackThresholdNotes		= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYDecommitTotalFreeThresholdNotes		= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYLockPrefixTableNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYMaximumAllocationSizeNotes			= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYVirtualMemoryThresholdNotes			= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYProcessHeapFlagsNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYProcessAffinityMaskNotes				= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYCSDVersionNotes						= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYReserved1Notes						= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYEditListNotes							= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYSecurityCookieNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYSEHandlerTableNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYSEHandlerCountNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardCFCheckFunctionPointerNotes		= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardCFDispatchFunctionPointerNotes	= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardCFFunctionTableNotes				= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardCFFunctionCountNotes				= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardFlagsNotes						= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYCodeIntegrityNotes					= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardAddressTakenIatEntryTableNotes	= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardAddressTakenIatEntryCountNotes	= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardLongJumpTargetTableNotes			= "";
	private String IMAGE_LOAD_CONFIG_DIRECTORYGuardLongJumpTargetCountNotes			= "";

	//IMAGE_DELAY_IMPORT_DESCRIPTOR notes
	private String IMAGE_DELAY_IMPORT_DESCRIPTORNotes				= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORgrAttrsNotes		= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORszNameNotes			= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORphmodNotes			= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORpIATNotes			= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORpINTNotes			= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORpBoundIATNotes		= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORpUnloadIATNotes		= "";
	private String IMAGE_DELAY_IMPORT_DESCRIPTORdwTimeStampNotes	= "";

	//DELAY_IMPORT notes
	private String DELAY_IMPORTDllNameNotes							= "";

	//DELAY_IMPORT_ADDRESS_TABLE notes
	private String DELAY_IMPORT_ADDRESS_TABLENotes					= "";
	private String DELAY_IMPORT_ADDRESS_TABLEFunctionNotes			= "";

	//DELAY_IMPORT_NAME_TABLE notes
	private String DELAY_IMPORT_NAME_TABLENotes						= "";
	private String DELAY_IMPORT_NAME_TABLEOrdinalNotes				= "";
	private String DELAY_IMPORT_NAME_TABLEAddressOfDataNotes		= "";

	//DELAY_BOUND_IMPORT_ADDRESS_TABLE notes
	private String DELAY_BOUND_IMPORT_ADDRESS_TABLENotes				= "";
	private String DELAY_BOUND_IMPORT_ADDRESS_TABLEOrdinalNotes			= "";
	private String DELAY_BOUND_IMPORT_ADDRESS_TABLEAddressOfDataNotes	= "";

	//DELAY_UNLOAD_IMPORT_ADDRESS_TABLE notes
	private String DELAY_UNLOAD_IMPORT_ADDRESS_TABLENotes				= "";
	private String DELAY_UNLOAD_IMPORT_ADDRESS_TABLEOrdinalNotes		= "";
	private String DELAY_UNLOAD_IMPORT_ADDRESS_TABLEAddressOfDataNotes	= "";


	//サイズ定数
	private final static int BYTE		= 0x1;
	private final static int UBYTE		= 0x1;
	private final static int WORD 		= 0x2;
	private final static int DWORD		= 0x4;
	private final static int ULONGLONG	= 0x8;

	private final static int SHORT		= 0x2;
	private final static int USHORT		= 0x2;
	private final static int LONG		= 0x4;
	private final static int ULONG		= 0x4;


	//Unwind flag
	private final byte UNW_FLAG_NHANDLER	= 0x0;
	private final byte UNW_FLAG_EHANDLER	= 0x1;
	private final byte UNW_FLAG_UHANDLER	= 0x2;
	private final byte UNW_FLAG_CHAININFO	= 0x4;

	//Unwind operation code
	private final byte UWOP_PUSH_NONVOL		= 0;
	private final byte UWOP_ALLOC_LARGE		= 1;
	private final byte UWOP_ALLOC_SMALL		= 2;
	private final byte UWOP_SET_FPREG		= 3;
	private final byte UWOP_SAVE_NONVOL		= 4;
	private final byte UWOP_SAVE_NONVOL_FAR	= 5;
	private final byte UWOP_SAVE_XMM128		= 8;
	private final byte UWOP_SAVE_XMM128_FAR	= 9;
	private final byte UWOP_PUSH_MACHFRAME	= 10;


	//構造体サイズ
	private int IMAGE_DOS_HEADER_SIZE				= 0;
	private int DOS_STUB_SIZE					= 0;
	private int RICH_HEADER_SIZE					= 0;
	private int IMAGE_FILE_HEADER_SIZE				= 0;
	private int IMAGE_OPTIONAL_HEADER_SIZE			= 0;
	private int IMAGE_NT_HEADER_SIZE				= 0;
	private int IMAGE_DATA_DIRECTORY_SIZE			= 0;
	private int IMAGE_SECTION_HRADER_SIZE			= 0;
	private int IMAGE_EXPORT_DIRECTORY_SIZE			= 0;
	private int IMAGE_IMPORT_DESCRIPTOR_SIZE		= 0;
	private int PIMAGE_THUNK_DATA_SIZE				= 0;
	private int IMAGE_THUNK_DATA32_SIZE				= 0;
	private int IMAGE_THUNK_DATA64_SIZE				= 0;
	private int IMAGE_RESOURCE_DIRECTORY_SIZE		= 0;
	private int RESOURCE_DIRECTORY_ENTRY_SIZE		= 0;
	private int RESOURCE_DATA_ENTRY_SIZE			= 0;
	private int IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE		= 0;
	private int IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE		= 0;
	private int IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE			= 0;
	private int IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE		= 0;
	private int IMAGE_DEBUG_DIRECTRY_SIZE					= 0;
	private int IMAGE_TLS_DIRECTORY32_SIZE					= 0;
	private int IMAGE_TLS_DIRECTORY64_SIZE					= 0;
	private int PIMAGE_TLS_CALLBACK32_SIZE					= 0;
	private int PIMAGE_TLS_CALLBACK64_SIZE					= 0;
	private int IMAGE_LOAD_CONFIG_DIRECTORY32_SIZE			= 0;
	private int IMAGE_LOAD_CONFIG_DIRECTORY64_SIZE			= 0;


	private int IMAGE_DELAY_IMPORT_DESCRIPTOR_SIZE			= 0;


	//
	private int IMAGE_SIZEOF_SHORT_NAME	= 8;


	//先頭アドレス
	private String IMAGE_DOS_HEADER_START_ADDR						= "00000000";
	private String DOS_STUB_START_ADDR						= "00000040";
	private String RICH_HEADER_START_ADDR							= "00000080";
	private String IMAGE_NT_HEADER_START_ADDR						= "";
	private String IMAGE_FILE_HEADER_START_ADDR						= "";
	private String IMAGE_OPTIONAL_HEADER_START_ADDR					= "";
	private String IMAGE_DIRECTORY_ENTRY_EXPORT_START_ADDR			= "";
	private String IMAGE_DIRECTORY_ENTRY_IMPORT_START_ADDR			= "";
	private String IMAGE_DIRECTORY_ENTRY_RESOURCE_START_ADDR		= "";
	private String IMAGE_DIRECTORY_ENTRY_EXCEPTION_START_ADDR		= "";
	private String IMAGE_DIRECTORY_ENTRY_SECURITY_START_ADDR		= "";
	private String IMAGE_DIRECTORY_ENTRY_BASERELOC_START_ADDR		= "";
	private String IMAGE_DIRECTORY_ENTRY_DEBUG_START_ADDR			= "";
	private String IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_START_ADDR	= "";
	private String IMAGE_DIRECTORY_ENTRY_GLOBALPTR_START_ADDR		= "";
	private String IMAGE_DIRECTORY_ENTRY_TLS_START_ADDR				= "";
	private String IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_START_ADDR		= "";
	private String IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_START_ADDR	= "";
	private String IMAGE_DIRECTORY_ENTRY_IAT_START_ADDR				= "";
	private String IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_START_ADDR	= "";
	private String IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_START_ADDR	= "";
	private String IMAGE_SECTION_HEADER_START_ADDR					= "";

	//Item
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_EXPORT_ITEM			= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_IMPORT_ITEM			= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_RESOURCE_ITEM		= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_EXCEPTION_ITEM		= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_SECURITY_ITEM		= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_BASERELOC_ITEM		= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_DEBUG_ITEM			= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_ITEM	= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_GLOBALPTR_ITEM		= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_TLS_ITEM				= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_ITEM		= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_ITEM	= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_IAT_ITEM				= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_ITEM	= null;
	private TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_ITEM	= null;

	//Raw、RVA、SIZE
	private String IMAGE_DIRECTORY_ENTRY_EXPORT_RAW			= "";
	private String IMAGE_DIRECTORY_ENTRY_IMPORT_RAW			= "";
	private String IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW		= "";
	private String IMAGE_DIRECTORY_ENTRY_EXCEPTION_RAW		= "";
	private String IMAGE_DIRECTORY_ENTRY_SECURITY_RAW		= "";
	private String IMAGE_DIRECTORY_ENTRY_BASERELOC_RAW		= "";
	private String IMAGE_DIRECTORY_ENTRY_DEBUG_RAW			= "";
	private String IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RAW	= "";
	private String IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RAW		= "";
	private String IMAGE_DIRECTORY_ENTRY_TLS_RAW			= "";
	private String IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RAW	= "";
	private String IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RAW	= "";
	private String IMAGE_DIRECTORY_ENTRY_IAT_RAW			= "";
	private String IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RAW	= "";
	private String IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RAW	= "";

	private String IMAGE_DIRECTORY_ENTRY_EXPORT_RVA			= "";
	private String IMAGE_DIRECTORY_ENTRY_IMPORT_RVA			= "";
	private String IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA		= "";
	private String IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA		= "";
	private String IMAGE_DIRECTORY_ENTRY_SECURITY_RVA		= "";
	private String IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA		= "";
	private String IMAGE_DIRECTORY_ENTRY_DEBUG_RVA			= "";
	private String IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RVA	= "";
	private String IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RVA		= "";
	private String IMAGE_DIRECTORY_ENTRY_TLS_RVA			= "";
	private String IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA	= "";
	private String IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RVA	= "";
	private String IMAGE_DIRECTORY_ENTRY_IAT_RVA			= "";
	private String IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA	= "";
	private String IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RVA	= "";

	private int IMAGE_DIRECTORY_ENTRY_EXPORT_RVA_SIZE			= 0;
	private int IMAGE_DIRECTORY_ENTRY_IMPORT_RVA_SIZE			= 0;
	private int IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA_SIZE			= 0;
	private int IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_SECURITY_RVA_SIZE			= 0;
	private int IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_DEBUG_RVA_SIZE			= 0;
	private int IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_TLS_RVA_SIZE				= 0;
	private int IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE				= 0;
	private int IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA_SIZE		= 0;
	private int IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RVA_SIZE	= 0;

	//イメージベースアドレス
	private String imageBaseAddrStr	= "";

	//セクション数
	private int sectionCount	= 0;

	//セクション情報格納
	private ArrayList<Section> sectionList	= null;

	//残りデータ情報
	private String remainingDataRawAddr	= "";
	private int reaminingDataRawSize		= 0;

	//Magic number
	private String magicNumber	= "";

	//ターゲットプラットフォーム
	private String targetPlatform	= "";

	//

	//ハイライト用
	private int highlightStartAddr	= 0;
	private int highlightEndAddr	= 0;


	public ApplicationController(Stage stage) {
		this.stage = stage;
		fileOpenChooser.setTitle("File Open");
		fileExportChooser.setTitle("File Export");
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {

		//機能停止
/*
		idFileExport.setDisable(true);
		idBinTable.setEditable(false);
		idRerun.setDisable(true);
*/
	}

	protected byte[] parseHexBinary(String s){
		int len = s.length();

		if((len&1) != 0){
			throw new IllegalArgumentException("Odd length");
		}

		byte[] out = new byte[len/2];

		for(int i=0; i<len; i+=2){
			int hi = Character.digit(s.charAt(i), 16);
			int lo = Character.digit(s.charAt(i + 1), 16);

			if(hi==-1 || lo==-1) {
				throw new IllegalArgumentException("Invalid hex char");
			}

			out[i/2] = (byte)((hi<<4)+lo);
		}

		return out;
	}

	@FXML
	protected void onFileOpen(ActionEvent evt) {

		idConsole.clear();

		//バイナリテーブル表示
		boolean b	= binTableShow();

		//PE解析、表示
		if(b) {
			win32PETreeTableShow();
		}else {
			idConsole.setText("Please select a file to open.");
		}
	}

	@FXML
	protected void onFileExport(ActionEvent evt){

		idConsole.clear();

		int lastLineno	= binTableRecordList.size()-1;

		if(lastLineno>-1){

			int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
			int byteCount	= lastLineno*16+lastByteNum;

//			System.out.println("lastLineno="+lastLineno);
//			System.out.println("lastByteNum="+lastByteNum);
//			System.out.println("byteCount="+byteCount);

			File outputBinFile	= fileExportChooser.showSaveDialog(stage);

			if(outputBinFile!=null){

				try{

					FileOutputStream fos		= new FileOutputStream(outputBinFile);
					BufferedOutputStream bos	= new BufferedOutputStream(fos);

					//出力データの作成
					byte[] outputData	= getBintableBytes(0, byteCount);

					bos.write(outputData);

					bos.flush();
					bos.close();

				}catch(Exception e){

					String message	= "An error occured.";
//					message.concat("Please look at the error file(error.txt).");
					idConsole.setText(message);

					String alertType				= "ERROR";
					String title					= "ERROR";
					String headerText				= "ERROR";
					String contentText				= "An error occured.";
					StringWriter sw	= new StringWriter();
					e.printStackTrace(new PrintWriter(sw));
					String expandableContentText	= sw.toString();

					alertMessageBox(alertType, title, headerText, contentText, expandableContentText);
				}
			}else{
				idConsole.setText("Please select a file to export.");
			}
		}else{
			idConsole.setText("There are no export data.");
		}
	}

	@FXML
	protected void onMouseClickedWinPE32TreeTableView(MouseEvent evt) {

		TreeItem<WinPE32TreeTableRecord> item	= idWinPE32TreeTableView.getSelectionModel().getSelectedItem();

		if(item != null) {
			WinPE32TreeTableRecord record	= item.getValue();
			String strStartAddr				= record.getRaw();
			String strSize					= record.getSize();
			int startAddr					= 0;
			int size						= 0;
			int endAddr						= 0;
			int lineno						= 0;

//			System.out.println("startAddr="+startAddr);
//			System.out.println("size="+size);

			//アドレスがあれば
			if(!strStartAddr.equals("") && !strSize.equals("00000000")){
				startAddr					= getStringToInt(strStartAddr, false);
				size						= getStringToInt(strSize, false);
				endAddr						= startAddr+size;
				lineno						= startAddr/16;

				//行移動
				BinTableRecord binTableRecord 	= idBinTable.getItems().get(lineno);
				idBinTable.scrollTo(binTableRecord);

				//ハイライト
				highlightStartAddr	= startAddr;
				highlightEndAddr	= endAddr;
				idBinTable.refresh();

			}
		}
	}

	@FXML
	protected void onRerun(ActionEvent evt){

		idConsole.clear();

		//PE解析、表示
		if(binTableRecordList.size()!=0) {
			win32PETreeTableShow();
		}

	}

	@FXML
	protected void onDump(ActionEvent evt){

		if(!binTableRecordList.isEmpty()){
			try {
				URL dumpfxml 		= getClass().getResource("layout_dump.fxml");
				FXMLLoader dumpldr 	= new FXMLLoader(dumpfxml, null);
				Stage dumpstage 	= new Stage();
				DumpController dc 	= new DumpController(dumpstage, this);
				dumpldr.setController(dc);
				Parent dumproot 	= dumpldr.load();
				dumpstage.setTitle("Data Dump");
				Scene dumpscene		= new Scene(dumproot);
				if(darkmode==false){
					dumpscene.getStylesheets().add(getClass().getResource("application_dump.css").toExternalForm());
				}else{
					dumpscene.getStylesheets().add(getClass().getResource("application_dump_dark.css").toExternalForm());
				}
				dumpstage.setScene(dumpscene);
				dumpstage.show();
			}catch(Exception e) {
				String message	= "An error occured.";
//				message.concat("Please look at the error file(error.txt).");
				idConsole.setText(message);

				String alertType				= "ERROR";
				String title					= "ERROR";
				String headerText				= "ERROR";
				String contentText				= "An error occured.";
				StringWriter sw	= new StringWriter();
				e.printStackTrace(new PrintWriter(sw));
				String expandableContentText	= sw.toString();

				alertMessageBox(alertType, title, headerText, contentText, expandableContentText);
			}
		}
	}

	private boolean binTableShow() {

		try {
			File inputBinFile 		= fileOpenChooser.showOpenDialog(stage);

			if(inputBinFile == null) {
				return false;
			}

			FileInputStream fis 	= new FileInputStream(inputBinFile);
			BufferedInputStream bis = new BufferedInputStream(fis);

			rootName				= inputBinFile.getName();

			int rb 					= 0;
			int bytecount			= 0;
			int lineno				= 0;
			String hexStr			= null;
			String charStr			= null;
			ByteBuffer buffer		= null;

			if(binTableRecordList.size() != 0 ) {
				binTableRecordList.clear();
			}

			if(winPE32TreeTableRecordList.size() != 0) {
				winPE32TreeTableRecordList.clear();
			}

			//1レコード目
			BinTableRecord	record	= new BinTableRecord(String.format("%08X", lineno));
			binTableRecordList.add(record);

			while((rb = bis.read()) != -1) {
				switch (bytecount) {
					case 0:
						//2レコード目以降
						if(lineno != 0){
							record	= new BinTableRecord(String.format("%08X", lineno));
							binTableRecordList.add(record);
							//System.out.println("lineno="+String.format("%08X", lineno));
						}
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", );
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin00(hexStr);
						record.setBin0(charStr);

						//初期データ保存
						record.setBin00Old(hexStr);
						record.setBin0Old(charStr);

						bytecount++;

						//次レコードのため
						lineno += 16;
						break;
					case 1:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin01(hexStr);
						record.setBin1(charStr);

						//初期データ保存
						record.setBin01Old(hexStr);
						record.setBin1Old(charStr);

						bytecount++;
						break;
					case 2:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin02(hexStr);
						record.setBin2(charStr);

						//初期データ保存
						record.setBin02Old(hexStr);
						record.setBin2Old(charStr);

						bytecount++;
						break;
					case 3:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin03(hexStr);
						record.setBin3(charStr);

						//初期データ保存
						record.setBin03Old(hexStr);
						record.setBin3Old(charStr);

						bytecount++;
						break;
					case 4:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin04(hexStr);
						record.setBin4(charStr);

						//初期データ保存
						record.setBin04Old(hexStr);
						record.setBin4Old(charStr);

						bytecount++;
						break;
					case 5:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin05(hexStr);
						record.setBin5(charStr);

						//初期データ保存
						record.setBin05Old(hexStr);
						record.setBin5Old(charStr);

						bytecount++;
						break;
					case 6:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin06(hexStr);
						record.setBin6(charStr);

						//初期データ保存
						record.setBin06Old(hexStr);
						record.setBin6Old(charStr);

						bytecount++;
						break;
					case 7:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin07(hexStr);
						record.setBin7(charStr);

						//初期データ保存
						record.setBin07Old(hexStr);
						record.setBin7Old(charStr);

						bytecount++;
						break;
					case 8:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin08(hexStr);
						record.setBin8(charStr);

						//初期データ保存
						record.setBin08Old(hexStr);
						record.setBin8Old(charStr);

						bytecount++;
						break;
					case 9:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin09(hexStr);
						record.setBin9(charStr);

						//初期データ保存
						record.setBin09Old(hexStr);
						record.setBin9Old(charStr);

						bytecount++;
						break;
					case 10:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin0A(hexStr);
						record.setBinA(charStr);

						//初期データ保存
						record.setBin0AOld(hexStr);
						record.setBinAOld(charStr);

						bytecount++;
						break;
					case 11:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin0B(hexStr);
						record.setBinB(charStr);

						//初期データ保存
						record.setBin0BOld(hexStr);
						record.setBinBOld(charStr);

						bytecount++;
						break;
					case 12:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin0C(hexStr);
						record.setBinC(charStr);

						//初期データ保存
						record.setBin0COld(hexStr);
						record.setBinCOld(charStr);

						bytecount++;
						break;
					case 13:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin0D(hexStr);
						record.setBinD(charStr);

						//初期データ保存
						record.setBin0DOld(hexStr);
						record.setBinDOld(charStr);

						bytecount++;
						break;
					case 14:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin0E(hexStr);
						record.setBinE(charStr);

						//初期データ保存
						record.setBin0EOld(hexStr);
						record.setBinEOld(charStr);

						bytecount++;
						break;
					case 15:
						hexStr = String.format("%02X", rb & 0xff).toUpperCase();
						//charStr = String.format("%c", rb & 0xff);
						buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
						charStr = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

						//System.out.println(hexStr);
						record.setBin0F(hexStr);
						record.setBinF(charStr);

						//初期データ保存
						record.setBin0FOld(hexStr);
						record.setBinFOld(charStr);

						bytecount = 0;
						break;
					default:
						break;
				}
			}

			bis.close();
			fis.close();

		} catch(Exception e) {

//			try{
//				StringWriter sw	= new StringWriter();
//				e.printStackTrace(new PrintWriter(sw));
//				File errorFile			= new File("error.txt");
//				FileWriter fileWriter	= new FileWriter(errorFile);
//				fileWriter.write(sw.toString());
//				fileWriter.close();
//			}catch(Exception e2) {
//				e.printStackTrace();
//			}

			String message	= "An error occured.";
//			message.concat("Please look at the error file(error.txt).");
			idConsole.setText(message);

			String alertType				= "ERROR";
			String title					= "ERROR";
			String headerText				= "ERROR";
			String contentText				= "An error occured.";
			StringWriter sw	= new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			String expandableContentText	= sw.toString();

			alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

		}

		idBinLineNo.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("lineno"));
		idBin00.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin00"));
		idBin01.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin01"));
		idBin02.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin02"));
		idBin03.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin03"));
		idBin04.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin04"));
		idBin05.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin05"));
		idBin06.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin06"));
		idBin07.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin07"));
		idBin08.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin08"));
		idBin09.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin09"));
		idBin0A.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0A"));
		idBin0B.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0B"));
		idBin0C.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0C"));
		idBin0D.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0D"));
		idBin0E.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0E"));
		idBin0F.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0F"));
//		idBinSpace.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binspace"));
		idBin0.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin0"));
		idBin1.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin1"));
		idBin2.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin2"));
		idBin3.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin3"));
		idBin4.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin4"));
		idBin5.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin5"));
		idBin6.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin6"));
		idBin7.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin7"));
		idBin8.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin8"));
		idBin9.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("bin9"));
		idBinA.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binA"));
		idBinB.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binB"));
		idBinC.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binC"));
		idBinD.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binD"));
		idBinE.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binE"));
		idBinF.setCellValueFactory(new PropertyValueFactory<BinTableRecord, String>("binF"));

		idBin00.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin00(record.getBin00Old());
								record.setBin0(record.getBin0Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin00.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin00(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin01.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin01(record.getBin01Old());
								record.setBin1(record.getBin1Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin01.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin01(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin1(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin02.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin02(record.getBin02Old());
								record.setBin2(record.getBin2Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin02.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin02(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin2(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin03.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin03(record.getBin03Old());
								record.setBin3(record.getBin3Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin03.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin03(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin3(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin04.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin04(record.getBin04Old());
								record.setBin4(record.getBin4Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin04.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin04(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin4(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin05.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin05(record.getBin05Old());
								record.setBin5(record.getBin5Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin05.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin05(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin5(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin06.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin06(record.getBin06Old());
								record.setBin6(record.getBin6Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin06.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin06(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin6(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin07.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin07(record.getBin07Old());
								record.setBin7(record.getBin7Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin07.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin07(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin7(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin08.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin08(record.getBin08Old());
								record.setBin8(record.getBin8Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin08.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin08(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin8(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin09.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin09(record.getBin09Old());
								record.setBin9(record.getBin9Old());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin09.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin09(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin9(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin0A.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin0A(record.getBin0AOld());
								record.setBinA(record.getBinAOld());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin0A.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0A(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBinA(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin0B.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin0B(record.getBin0BOld());
								record.setBinB(record.getBinBOld());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin0B.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0B(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBinB(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin0C.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin0C(record.getBin0COld());
								record.setBinC(record.getBinCOld());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin0C.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0C(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBinC(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin0D.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin0D(record.getBin0DOld());
								record.setBinD(record.getBinDOld());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin0D.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0D(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBinD(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin0E.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin0E(record.getBin0EOld());
								record.setBinE(record.getBinEOld());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin0E.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0E(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBinE(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

		idBin0F.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						final EditBinTableCell cell = new EditBinTableCell(new DefaultStringConverter());
						ContextMenu contextMenu	= new ContextMenu();
						cell.setContextMenu(contextMenu);
						MenuItem menuItem	= new MenuItem("InitialValue");
						menuItem.setOnAction(new EventHandler<ActionEvent>(){
							@Override
							public void handle(ActionEvent e){
								int cellrow				= cell.getTableRow().getIndex();
								BinTableRecord record	= cell.getTableView().getItems().get(cellrow);

								record.setBin0F(record.getBin0FOld());
								record.setBinF(record.getBinFOld());

								//再表示
								idBinTable.refresh();
							}
						});
						contextMenu.getItems().add(menuItem);

						cell.graphicProperty().addListener(new InvalidationListener(){
							@Override
							public void invalidated(Observable arg0){
								if(cell.getGraphic() instanceof TextField){
									((TextField)cell.getGraphic()).setContextMenu(cell.getContextMenu());;
								}
							}});
						return cell;
					}});
		idBin0F.setOnEditCommit(new EventHandler<CellEditEvent<BinTableRecord, String>>() {
			@Override
			public void handle(CellEditEvent<BinTableRecord, String> t) {

				String newData	= t.getNewValue();
				Pattern p		= Pattern.compile("^[0-9A-F]{2}$");

				if(newData.length()==2){
					Matcher m	= p.matcher(newData);
					if(m.find()){
						((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBin0F(newData);

						try{
							byte[] data	= parseHexBinary(newData);
							int rb		= (int)data[0];
							ByteBuffer buffer	= ByteBuffer.allocate(Integer.SIZE/Byte.BYTES);
							String newCharData = new String(buffer.putInt(rb&0xff).array(), "US-ASCII");

							((BinTableRecord) t.getTableView().getItems().get(t.getTablePosition().getRow())).setBinF(newCharData);

						}catch(Exception e){

							String message	= "An error occured.";
//							message.concat("Please look at the error file(error.txt).");
							idConsole.setText(message);

							String alertType				= "ERROR";
							String title					= "ERROR";
							String headerText				= "ERROR";
							String contentText				= "An error occured.";
							StringWriter sw	= new StringWriter();
							e.printStackTrace(new PrintWriter(sw));
							String expandableContentText	= sw.toString();

							alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

						}
					}
				}
				//再表示
				idBinTable.refresh();
			}
		});

//		idBinSpace.setCellFactory(
//				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
//					@Override
//					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
//						return new BinTableCell();
//					}});

		idBin0.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin1.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin2.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin3.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin4.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin5.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin6.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin7.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin8.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBin9.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBinA.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBinB.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBinC.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBinD.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBinE.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});
		idBinF.setCellFactory(
				new Callback<TableColumn<BinTableRecord, String>, TableCell<BinTableRecord, String>>(){
					@Override
					public TableCell<BinTableRecord, String> call(TableColumn<BinTableRecord, String> record) {
						return new BinTableCell();
					}});

		idBinTable.setItems(binTableRecordList);

		return true;
	}

	public class EditBinTableCell extends TextFieldTableCell<BinTableRecord, String> {

		EditBinTableCell(StringConverter<String> converter){
			super(converter);
		}

		@Override
		public void updateItem(String item, boolean empty) {
			super.updateItem(item, empty);

			int cellrow		= getTableRow().getIndex();
			int cellcolumn	= Integer.parseInt(getTableColumn().getText(), 16);
			int cellno		= cellrow*16+cellcolumn;

//			System.out.println("cellno="+ Integer.toHexString(cellno));
//			System.out.println("highlightStartAddr="+ Integer.toHexString(highlightStartAddr));
//			System.out.println("highlightEndAddr="+ Integer.toHexString(highlightEndAddr));

			if(item != null) {
				if(cellno ==0 && highlightStartAddr == 0) {
					setText(item.toString());
					getStyleClass().clear();

					if(binTableRecordList.get(cellrow).getBin0OldData(cellcolumn).equals(item.toString())){
						getStyleClass().add("bin-table-cell-highlight");
					}else {
						getStyleClass().add("bin-table-cell-highlight-change");
					}

				}else if(cellno >= highlightStartAddr && cellno < highlightEndAddr) {
					setText(item.toString());
					getStyleClass().clear();

					if(binTableRecordList.get(cellrow).getBin0OldData(cellcolumn).equals(item.toString())){
						getStyleClass().add("bin-table-cell-highlight");
					}else {
						getStyleClass().add("bin-table-cell-highlight-change");
					}

				}else {
					setText(item.toString());
					getStyleClass().clear();

					if(binTableRecordList.get(cellrow).getBin0OldData(cellcolumn).equals(item.toString())){
						getStyleClass().add("bin-table-cell");
					}else {
						getStyleClass().add("bin-table-cell-change");
					}

				}

//				if(cellno == highlightStartAddr) {
//					BinTableRecord binTableRecord 	= getTableView().getItems().get(cellno);
//					getTableView().scrollTo(binTableRecord);

//					getTableView().getSelectionModel().setCellSelectionEnabled(true);
//					getTableView().requestFocus();
//					getTableView().getSelectionModel().select(cellrow, getTableColumn());
//				}
			}
		}




	};

	public class BinTableCell extends TableCell<BinTableRecord, String> {

		@Override
		public void updateItem(String item, boolean empty) {
			super.updateItem(item, empty);

			int cellrow		= getTableRow().getIndex();
			int cellcolumn	= Integer.parseInt(getTableColumn().getText(), 16);
			int cellno		= cellrow*16+cellcolumn;

//			System.out.println("cellno="+ Integer.toHexString(cellno));
//			System.out.println("highlightStartAddr="+ Integer.toHexString(highlightStartAddr));
//			System.out.println("highlightEndAddr="+ Integer.toHexString(highlightEndAddr));


			if(item != null) {
				if(cellno ==0 && highlightStartAddr == 0) {
					setText(item.toString());
					getStyleClass().clear();

					if(binTableRecordList.get(cellrow).getBinOldData(cellcolumn).equals(item.toString())){
						getStyleClass().add("bin-table-cell-highlight");
					}else {
						getStyleClass().add("bin-table-cell-highlight-change");
					}

				}else if(cellno >= highlightStartAddr && cellno < highlightEndAddr) {
					setText(item.toString());
					getStyleClass().clear();

					if(binTableRecordList.get(cellrow).getBinOldData(cellcolumn).equals(item.toString())){
						getStyleClass().add("bin-table-cell-highlight");
					}else {
						getStyleClass().add("bin-table-cell-highlight-change");
					}

				}else {
					setText(item.toString());
					getStyleClass().clear();

					if(binTableRecordList.get(cellrow).getBinOldData(cellcolumn).equals(item.toString())){
						getStyleClass().add("bin-table-cell");
					}else {
						getStyleClass().add("bin-table-cell-change");
					}

				}

//			if(item != null) {
//				if(cellno ==0 && highlightStartAddr == 0) {
//					setText(item.toString());
//					getStyleClass().clear();
//					getStyleClass().add("bin-table-cell-highlight");
//				}else if(cellno >= highlightStartAddr && cellno < highlightEndAddr) {
//					setText(item.toString());
//					getStyleClass().clear();
//					getStyleClass().add("bin-table-cell-highlight");
//				}else {
//					setText(item.toString());
//					getStyleClass().clear();
//					getStyleClass().add("bin-table-cell");
//				}

//				if(cellno == highlightStartAddr) {
//					BinTableRecord binTableRecord 	= getTableView().getItems().get(cellno);
//					getTableView().scrollTo(binTableRecord);

//					getTableView().getSelectionModel().setCellSelectionEnabled(true);
//					getTableView().requestFocus();
//					getTableView().getSelectionModel().select(cellrow, getTableColumn());
//				}
			}
		}
	};

	private void win32PETreeTableShow() {

		/*
		 * データ初期化
		 */
		//構造体サイズ
		IMAGE_DOS_HEADER_SIZE					= WORD*30+DWORD;
		DOS_STUB_SIZE						= 0x40;
		IMAGE_FILE_HEADER_SIZE					= WORD*4+DWORD*3;
		IMAGE_DATA_DIRECTORY_SIZE				= DWORD*2;
		IMAGE_OPTIONAL_HEADER_SIZE				= BYTE*2+WORD*9+DWORD*19+IMAGE_DATA_DIRECTORY_SIZE*16; 	//PE32の場合
		IMAGE_NT_HEADER_SIZE					= DWORD + IMAGE_FILE_HEADER_SIZE + IMAGE_OPTIONAL_HEADER_SIZE;
		IMAGE_SECTION_HRADER_SIZE				= BYTE*IMAGE_SIZEOF_SHORT_NAME+WORD*2+DWORD*7;
		IMAGE_EXPORT_DIRECTORY_SIZE				= WORD*2+DWORD*9;
		IMAGE_IMPORT_DESCRIPTOR_SIZE			= DWORD*5;
		PIMAGE_THUNK_DATA_SIZE					= DWORD;
		IMAGE_THUNK_DATA32_SIZE					= DWORD;
		IMAGE_THUNK_DATA64_SIZE					= ULONGLONG;
		IMAGE_RESOURCE_DIRECTORY_SIZE			= DWORD*2+WORD*4;
		RESOURCE_DIRECTORY_ENTRY_SIZE			= DWORD*2;
		RESOURCE_DATA_ENTRY_SIZE				= DWORD*4;
		IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE	= DWORD*5;
		IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE	= DWORD*2;
		IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE		= DWORD*3;
		IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE	= DWORD*2;
		IMAGE_DEBUG_DIRECTRY_SIZE				= DWORD*6+WORD*2;
		PIMAGE_TLS_CALLBACK32_SIZE				= DWORD;
		PIMAGE_TLS_CALLBACK64_SIZE				= ULONGLONG;
		IMAGE_TLS_DIRECTORY32_SIZE				= DWORD*5+PIMAGE_TLS_CALLBACK32_SIZE;
		IMAGE_TLS_DIRECTORY64_SIZE				= DWORD*2+ULONGLONG*3+PIMAGE_TLS_CALLBACK64_SIZE;
		IMAGE_LOAD_CONFIG_DIRECTORY32_SIZE		= WORD*4+DWORD*16;
		IMAGE_LOAD_CONFIG_DIRECTORY64_SIZE		= WORD*4+DWORD*6+ULONGLONG*10;
		IMAGE_DELAY_IMPORT_DESCRIPTOR_SIZE		= DWORD*8;


		//先頭アドレス
		IMAGE_DOS_HEADER_START_ADDR						= "00000000";
		DOS_STUB_START_ADDR						= "00000040";
		RICH_HEADER_START_ADDR							= "00000080";
		IMAGE_NT_HEADER_START_ADDR						= "";
		IMAGE_FILE_HEADER_START_ADDR					= "";
		IMAGE_OPTIONAL_HEADER_START_ADDR				= "";
		IMAGE_DIRECTORY_ENTRY_EXPORT_START_ADDR			= "";
		IMAGE_DIRECTORY_ENTRY_IMPORT_START_ADDR			= "";
		IMAGE_DIRECTORY_ENTRY_RESOURCE_START_ADDR		= "";
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_START_ADDR		= "";
		IMAGE_DIRECTORY_ENTRY_SECURITY_START_ADDR		= "";
		IMAGE_DIRECTORY_ENTRY_BASERELOC_START_ADDR		= "";
		IMAGE_DIRECTORY_ENTRY_DEBUG_START_ADDR			= "";
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_START_ADDR	= "";
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_START_ADDR		= "";
		IMAGE_DIRECTORY_ENTRY_TLS_START_ADDR			= "";
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_START_ADDR	= "";
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_START_ADDR	= "";
		IMAGE_DIRECTORY_ENTRY_IAT_START_ADDR			= "";
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_START_ADDR	= "";
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_START_ADDR	= "";
		IMAGE_SECTION_HEADER_START_ADDR					= "";

		//Item
		IMAGE_DIRECTORY_ENTRY_EXPORT_ITEM			= null;
		IMAGE_DIRECTORY_ENTRY_IMPORT_ITEM			= null;
		IMAGE_DIRECTORY_ENTRY_RESOURCE_ITEM			= null;
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_SECURITY_ITEM			= null;
		IMAGE_DIRECTORY_ENTRY_BASERELOC_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_DEBUG_ITEM			= null;
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_TLS_ITEM				= null;
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_IAT_ITEM				= null;
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_ITEM		= null;
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_ITEM	= null;

		//Raw、RVA、SIZE
		IMAGE_DIRECTORY_ENTRY_EXPORT_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_IMPORT_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_SECURITY_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_BASERELOC_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_DEBUG_RAW				= "";
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RAW		= "";
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RAW			= "";
		IMAGE_DIRECTORY_ENTRY_TLS_RAW				= "";
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RAW		= "";
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RAW		= "";
		IMAGE_DIRECTORY_ENTRY_IAT_RAW				= "";
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RAW		= "";
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RAW	= "";

		IMAGE_DIRECTORY_ENTRY_EXPORT_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_IMPORT_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_SECURITY_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_DEBUG_RVA				= "";
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RVA		= "";
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RVA			= "";
		IMAGE_DIRECTORY_ENTRY_TLS_RVA				= "";
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA		= "";
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RVA		= "";
		IMAGE_DIRECTORY_ENTRY_IAT_RVA				= "";
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA		= "";
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RVA	= "";

		IMAGE_DIRECTORY_ENTRY_EXPORT_RVA_SIZE			= 0;
		IMAGE_DIRECTORY_ENTRY_IMPORT_RVA_SIZE			= 0;
		IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA_SIZE			= 0;
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_SECURITY_RVA_SIZE			= 0;
		IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_DEBUG_RVA_SIZE			= 0;
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_TLS_RVA_SIZE				= 0;
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE				= 0;
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA_SIZE		= 0;
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RVA_SIZE	= 0;

		//
		IMAGE_SIZEOF_SHORT_NAME	= 8;

		//イメージベースアドレス
		imageBaseAddrStr	= "";

		//セクション数
		sectionCount	= 0;

		//セクション情報格納
		sectionList	= null;

		//残りデータ情報
		remainingDataRawAddr	= "00000000";
		reaminingDataRawSize		= 0;

		//Magic number
		magicNumber	= "";

		//ターゲットプラットフォーム
		targetPlatform	= "";

		//ハイライト用
		highlightStartAddr	= 0;
		highlightEndAddr	= 0;


		/*
		 * 作成
		 */
		//root作成
		root	= new TreeItem<>(new WinPE32TreeTableRecord(rootName, rootRaw, rootRVA, rootOffset, rootSize, rootValue, rootAnalysis, rootNotes));
		root.setExpanded(true);
		idWinPE32TreeTableView.setRoot(root);

		idWinPE32TreeTableColumnName.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("name"));
		idWinPE32TreeTableColumnCheck.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("check"));
//		idWinPE32TreeTableColumnCheck.setCellFactory(new Callback<TreeTableColumn<WinPE32TreeTableRecord, String>, TreeTableCell<WinPE32TreeTableRecord, String>>(){
//			@Override
//			public TreeTableCell<WinPE32TreeTableRecord, String> call(TreeTableColumn<WinPE32TreeTableRecord, String> p){
//				return new WinPE32TreeTableCell();
//			}
//		});
		idWinPE32TreeTableColumnRaw.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("raw"));
		idWinPE32TreeTableColumnRVA.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("rva"));
		idWinPE32TreeTableColumnOffset.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("offset"));
		idWinPE32TreeTableColumnSize.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("size"));
		idWinPE32TreeTableColumnValue.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("value"));
		idWinPE32TreeTableColumnAnalysis.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("analysis"));
		idWinPE32TreeTableColumnNotes.setCellValueFactory(new TreeItemPropertyValueFactory<WinPE32TreeTableRecord, String>("notes"));

		idWinPE32TreeTableView.getColumns().set(0, idWinPE32TreeTableColumnName);
		idWinPE32TreeTableView.getColumns().set(1, idWinPE32TreeTableColumnCheck);
		idWinPE32TreeTableView.getColumns().set(2, idWinPE32TreeTableColumnRaw);
		idWinPE32TreeTableView.getColumns().set(3, idWinPE32TreeTableColumnRVA);
		idWinPE32TreeTableView.getColumns().set(4, idWinPE32TreeTableColumnOffset);
		idWinPE32TreeTableView.getColumns().set(5, idWinPE32TreeTableColumnSize);
		idWinPE32TreeTableView.getColumns().set(6, idWinPE32TreeTableColumnValue);
		idWinPE32TreeTableView.getColumns().set(7, idWinPE32TreeTableColumnAnalysis);
		idWinPE32TreeTableView.getColumns().set(8, idWinPE32TreeTableColumnNotes);

		idWinPE32TreeTableColumnName.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnCheck.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnRaw.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnRVA.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnOffset.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnSize.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnValue.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnAnalysis.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());
		idWinPE32TreeTableColumnNotes.setCellFactory(TextFieldTreeTableCell.forTreeTableColumn());

		idWinPE32TreeTableView.expandedItemCountProperty();

		boolean	b	= false;

		try {
			/*
			 * IMAGE_DOS_HEADER
			 */
			b =	makeImageDosHeader(root, IMAGE_DOS_HEADER_START_ADDR);

			if(!b) {
				idConsole.setText("It's not PE File format.");
				return;
			}

			/*
			 * DOS_STUB
			 */
			makeDosStub(root, DOS_STUB_START_ADDR);

			/*
			 * RICH_HEADER
			 */
			makeRichHeader(root, RICH_HEADER_START_ADDR);

			/*
			 * IMAGE_NT_HEADERS
			 */
			makeImageNtHeader(root, IMAGE_NT_HEADER_START_ADDR);

			/*
			 * IMAGE_SECTION_HEADER
			 */
			makeImageSectionHeader(root, IMAGE_SECTION_HEADER_START_ADDR);

			/*
			 * IMAGE_EXPORT_DIRECTORY
			 */
			makeImageExportDirectory(IMAGE_DIRECTORY_ENTRY_EXPORT_ITEM);

			/*
			 * IMAGE_IMPORT_DESCRIPTOR
			 */
			makeImageImportDescriptor(IMAGE_DIRECTORY_ENTRY_IMPORT_ITEM);

			/*
			 * IMAGE_RESOURCE_DIRECTORY
			 */
			makeImageResourceDirectory(IMAGE_DIRECTORY_ENTRY_RESOURCE_ITEM);

			/*
			 * IMAGE_RUNTIME_FUNCTION_ENTRY
			 */
			makeImageRuntimeFunctionEntry(IMAGE_DIRECTORY_ENTRY_EXCEPTION_ITEM);

			/*
			 * ATTRIBUTE_CERTIFICATE_ENTRY
			 */
			makeAttributeCertificateEntry(IMAGE_DIRECTORY_ENTRY_SECURITY_ITEM);

			/*
			 * IMAGE_BASE_RELOCATION
			 */
			makeImageBaseRelocation(IMAGE_DIRECTORY_ENTRY_BASERELOC_ITEM);

			/*
			 * IMAGE_DEBUG_DIRECTORY
			 */
			makeImageDebugDirectoty(IMAGE_DIRECTORY_ENTRY_DEBUG_ITEM);

			/*
			 * IMAGE_TLS_DIRECTORY
			 */
			makeImageTlsDirectory(IMAGE_DIRECTORY_ENTRY_TLS_ITEM);

			/*
			 * IMAGE_LOAD_CONFIG_DIRECTORY
			 */
			makeImageLoadConfigDirectory(IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_ITEM);

			/*
			 * IMPORT_ADDRESS_TABLE
			 */
			makeImportAddressTable(IMAGE_DIRECTORY_ENTRY_IAT_ITEM);

			/*
			 * IMAGE_DELAY_IMPORT_DESCRIPTOR
			 */
			makeImageDelayImportDescriptor(IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_ITEM);


		}catch(Exception e) {

//			try{
//				StringWriter sw	= new StringWriter();
//				e.printStackTrace(new PrintWriter(sw));
//				File errorFile			= new File("error.txt");
//				FileWriter fileWriter	= new FileWriter(errorFile);
//				fileWriter.write(sw.toString());
//				fileWriter.close();
//			}catch(Exception e2) {
//				e.printStackTrace();
//			}

			String message	= "An error occured.";
//			message.concat("Please look at the error file(error.txt).");
			idConsole.setText(message);

			String alertType				= "ERROR";
			String title					= "ERROR";
			String headerText				= "ERROR";
			String contentText				= "An error occured.";
			StringWriter sw	= new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			String expandableContentText	= sw.toString();

			alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

		}

	}


	public class WinPE32TreeTableCell extends TreeTableCell<WinPE32TreeTableRecord, String> {

		@Override
		public void updateItem(String item, boolean empty) {
			super.updateItem(item, empty);

			//int cellno		= getIndex();
			//int cellcolumn	= cellno % getTreeTableView().getColumns().size();

			if(item != null) {
				if(getTreeTableRow().getItem() != null){
					if(getTreeTableRow().getItem().getCheck().equals("*")){
						setText(item.toString());
						getStyleClass().clear();
						getStyleClass().add("winpe32-tree-table-check-hignligt");
					}else{
						setText(item.toString());
						getStyleClass().clear();
						getStyleClass().add("winpe32-tree-table-check");
					}
				}
			}
		}
	}


	private boolean makeImageDosHeader(TreeItem<WinPE32TreeTableRecord> root, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DOS_HEADER_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		String notes	= "";
		int v			= 0;

		//IMAGE_DOS_HEADER
		name		= "IMAGE_DOS_HEADER";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DOS_HEADER_SIZE;
		value		= "";
		analysis 	= "";
		notes		= IMAGE_DOS_HEADERNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DOS_HEADER					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DOS_HEADERItem 	= new TreeItem<>(IMAGE_DOS_HEADER);
//		IMAGE_DOS_HEADERItem.setExpanded(true);

		//0x00	WORD	e_magic
		name	= "e_magic";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		for(int i=offset; i<offset+size; i++){
			analysis	+= String.format("%c", data[i]);
		}
		notes	= e_magicNotes;
		beforesize	= size;

		if(!analysis.equals("MZ")) {
			return false;
		}

		WinPE32TreeTableRecord e_magic					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_magicItem	= new TreeItem<>(e_magic);
//		e_magicItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_magicItem);


		//0x02	WORD	e_cblp;
		name	= "e_cblp";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_cblpNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_cblp				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_cblpItem	= new TreeItem<>(e_cblp);
//		e_cblpItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_cblpItem);


		//0x04	WORD	e_cp;
		name	= "e_cp";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_cpNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_cp					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_cpItem	= new TreeItem<>(e_cp);
//		e_cpItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_cpItem);


		//0x06	WORD	e_crlc;
		name	= "e_crlc";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_crlcNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_crlc				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_crlcItem	= new TreeItem<>(e_crlc);
//		e_crlcItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_crlcItem);


		//0x08	WORD	e_charhdr;
		name	= "e_charhdr";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_charhdrNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_charhdr				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_charhdrItem	= new TreeItem<>(e_charhdr);
//		e_charhdrItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_charhdrItem);


		//0x0a	WORD	e_minalloc;
		name	= "e_minalloc";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_minallocNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_minalloc				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_minallocItem	= new TreeItem<>(e_minalloc);
//		e_minallocItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_minallocItem);


		//0x0c	WORD	e_maxalloc;
		name	= "e_maxalloc";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_maxallocNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_maxalloc				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_maxallocItem	= new TreeItem<>(e_maxalloc);
//		e_maxallocItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_maxallocItem);


		//0x0e	WORD	e_ss;
		name	= "e_ss";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_ssNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_ss					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_ssItem	= new TreeItem<>(e_ss);
//		e_ssItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_ssItem);


		//0x10	WORD	e_sp;
		name	= "e_sp";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_spNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_sp					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_spItem	= new TreeItem<>(e_sp);
//		e_spItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_spItem);


		//0x12	WORD	e_csum
		name	= "e_csum";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_csumNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_csum				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_csumItem	= new TreeItem<>(e_csum);
//		e_csumItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_csumItem);


		//0x14	WORD	e_ip
		name	= "e_ip";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_ipNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_ip					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_ipItem	= new TreeItem<>(e_ip);
//		e_ipItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_ipItem);


		//0x16	WORD	e_cs
		name	= "e_cs";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_csNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_cs					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_csItem	= new TreeItem<>(e_cs);
//		e_csItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_csItem);


		//0x18	WORD	e_lfarlc
		name	= "e_lfarlc";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_lfarlcNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_lfarlc					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_lfarlcItem	= new TreeItem<>(e_lfarlc);
//		e_lfarlcItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_lfarlcItem);


		//0x1a	WORD	e_ovno
		name	= "e_ovno";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_ovnoNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_ovno					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_ovnoItem	= new TreeItem<>(e_ovno);
//		e_ovnoItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_ovnoItem);


		//0x1c	WORD	e_res[4]
		name	= "e_res[4]";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD*4;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_resNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_res				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_resItem	= new TreeItem<>(e_res);
//		e_resItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_resItem);


		//0x24	WORD	e_oemid
		name	= "e_oemid";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_oemidNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_oemid				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_oemidItem	= new TreeItem<>(e_oemid);
//		e_oemidItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_oemidItem);


		//0x26	WORD	e_oeminfo
		name	= "e_oeminfo";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_oeminfoNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_oeminfo				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_oeminfoItem	= new TreeItem<>(e_oeminfo);
//		e_oeminfoItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_oeminfoItem);


		//0x28	WORD	e_res2[10]
		name	= "e_res2[10]";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD*10;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= e_res2Notes;
		beforesize	= size;

		WinPE32TreeTableRecord e_res2				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_res2Item	= new TreeItem<>(e_res2);
//		e_res2Item.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_res2Item);


		//0x3c	DWORD	e_lfanew
		name	= "e_lfanew";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		v			= getStringToInt(value, false);
		analysis	= "";
		notes		= e_lfanewNotes;
		beforesize	= size;

		WinPE32TreeTableRecord e_lfanew					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> e_lfanewItem	= new TreeItem<>(e_lfanew);
//		e_lfanewItem.setExpanded(true);
		IMAGE_DOS_HEADERItem.getChildren().add(e_lfanewItem);

		//IMAGE_NT_HEADERアドレス格納
		IMAGE_NT_HEADER_START_ADDR	= getAddStrAddr(IMAGE_DOS_HEADER_START_ADDR, false, value, false);

		//RICH_HEADERサイズ格納
		RICH_HEADER_SIZE		= v-getStringToInt(RICH_HEADER_START_ADDR, false);

		root.getChildren().add(IMAGE_DOS_HEADERItem);

		return true;

	}

	private void makeDosStub(TreeItem<WinPE32TreeTableRecord> root, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= DOS_STUB_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		String notes	= "";

		//DOS_STUB
		name		= "DOS_STUB";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= DOS_STUB_SIZE;
		value		= "";
		analysis 	= "";
		notes		= DOS_STUBNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord DOS_STUB					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DOS_STUBItem 	= new TreeItem<>(DOS_STUB);
//		DOS_STUBItem.setExpanded(true);
		root.getChildren().add(DOS_STUBItem);

	}

	private void makeRichHeader(TreeItem<WinPE32TreeTableRecord> root, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		if(RICH_HEADER_SIZE<=0){	//RICH_HEADERなし
			return;
		}

		int dataSize	= RICH_HEADER_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		String notes	= "";
		int v			= 0;
		int off			= 0;

		//カウント
		int count		= 0;

		//保存用
		int comp_id_count	= 0;
		int checksum		= 0;


		//RICH_HEADER
		name		= "RICH_HEADER";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= RICH_HEADER_SIZE;
		value		= "";
		analysis 	= "";
		notes		= RICH_HEADERNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord RICH_HEADER					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> RICH_HEADERItem 	= new TreeItem<>(RICH_HEADER);
//		RICH_HEADERItem.setExpanded(true);
		root.getChildren().add(RICH_HEADERItem);


		//0x00	DWORD	DanS_ID
		name	= "DanS_ID";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes	= RICH_HEADERDanS_IDNotes;
		beforesize	= size;

		WinPE32TreeTableRecord DanS_ID					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DanS_IDItem	= new TreeItem<>(DanS_ID);
//		DanS_IDItem.setExpanded(true);
		RICH_HEADERItem.getChildren().add(DanS_IDItem);


		//0x04	DWORD	Checksum_Padding_1
		name	= "Checksum_Padding_1";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes	= RICH_HEADERChecksum_PaddingNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Checksum_Padding_1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> Checksum_Padding_1Item	= new TreeItem<>(Checksum_Padding_1);
//		Checksum_Padding_1Item.setExpanded(true);
		RICH_HEADERItem.getChildren().add(Checksum_Padding_1Item);


		//0x04	DWORD	Checksum_Padding_2
		name	= "Checksum_Padding_2";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes	= RICH_HEADERChecksum_PaddingNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Checksum_Padding_2				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> Checksum_Padding_2Item	= new TreeItem<>(Checksum_Padding_2);
//		Checksum_Padding_2Item.setExpanded(true);
		RICH_HEADERItem.getChildren().add(Checksum_Padding_2Item);


		//0x0C	DWORD	Checksum_Padding_3
		name	= "Checksum_Padding_3";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes	= RICH_HEADERChecksum_PaddingNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Checksum_Padding_3				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> Checksum_Padding_3Item	= new TreeItem<>(Checksum_Padding_3);
//		Checksum_Padding_3Item.setExpanded(true);
		RICH_HEADERItem.getChildren().add(Checksum_Padding_3Item);


		off	= offset+beforesize;

		while(off<RICH_HEADER_SIZE){
			value	= "";
			for(int i=off; i<off+DWORD*2; i++){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}

			if(value.startsWith("52696368")){	//Rich
				value	= "";
				off		+= DWORD;

				//checksum
				for(int i=off+DWORD-1; i>=off; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}

				checksum	= getStringToInt(value, false);

				break;
			}

			comp_id_count++;
			off	+=	DWORD*2;
		}

		if(checksum==0){
			return;
		}


		value	= DanS_ID.getValue();
		v		= getStringToInt(value, false)^checksum;
		byte[] b = ByteBuffer.allocate(4).putInt(v).array();
		analysis	= "";
		analysis	+= "0x"+value+"^Checksum=";
		value	= "";
		for(int i=DWORD-1; i>=0; i--){
			value	+= String.format("%c", b[i]);
		}
		analysis	+= value;
		DanS_ID.setAnalysis(analysis);


		while(count<comp_id_count){

			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD*2;

			makeCompID(RICH_HEADERItem, String.format("%08X", raw).toUpperCase(), offset, count, checksum);

			beforesize	= size;
			count++;
		}


		//0xXX	DWORD	Rich_ID
		name	= "Rich_ID";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		for(int i=offset; i<offset+size; i++){
			analysis	+= String.format("%c", data[i]);
		}
		notes	= RICH_HEADERRich_IDNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Rich_ID					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> Rich_IDItem	= new TreeItem<>(Rich_ID);
//		Rich_IDItem.setExpanded(true);
		RICH_HEADERItem.getChildren().add(Rich_IDItem);


		//0xXX	DWORD	Checksum
		name	= "Checksum";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		analysis	+= "0x"+value;
		notes	= RICH_HEADERChecksumNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Checksum				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> ChecksumItem	= new TreeItem<>(Checksum);
//		ChecksumItem.setExpanded(true);
		RICH_HEADERItem.getChildren().add(ChecksumItem);

	}

	private void makeCompID(TreeItem<WinPE32TreeTableRecord> item, String strStartAddr, int off, int count, int checksum) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= DWORD*2;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		String notes	= "";
		int v			= 0;

		String strTmp	= "";


		//Comp_ID
		name		= "Comp_ID["+count+"]";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0;
		size		= DWORD*2;
		value		= "";
		analysis 	= "";
		notes		= RICH_HEADERComp_IDNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord Comp_ID					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", off).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> Comp_IDItem 	= new TreeItem<>(Comp_ID);
//		Comp_IDItem.setExpanded(true);
		item.getChildren().add(Comp_IDItem);


		//0x00	DWORD	Value
		name	= "Value";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		v			= getStringToInt(value, false)^checksum;
		analysis	= "";
		analysis	+= "0x"+value+"^Checksum=0x"+String.format("%08X", v).toUpperCase()+"\n";
		analysis	+= "id=0x"+String.format("%08X", v).toUpperCase()+">>0x10="+(v>>0x10)+"\n";
		analysis	+= "version=0x"+String.format("%08X", v).toUpperCase()+"&0xFFFF="+(v&0xffff)+"\n";
		notes	= RICH_HEADERValueNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Value				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> ValueItem	= new TreeItem<>(Value);
//		ValueItem.setExpanded(true);
		Comp_IDItem.getChildren().add(ValueItem);

		strTmp		= "";
		strTmp		+= "id="+(v>>0x10)+", "+"version="+(v&0xffff);


		//0x04	DWORD	Count
		name	= "Count";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i--){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		v			= getStringToInt(value, false)^checksum;
		analysis	= "";
		analysis	= "0x"+value+"^Checksum=0x"+String.format("%08X", v).toUpperCase()+"="+v;
		notes	= RICH_HEADERCountNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Count				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> CountItem	= new TreeItem<>(Count);
//		CountItem.setExpanded(true);
		Comp_IDItem.getChildren().add(CountItem);

		strTmp	+= ", ";
		strTmp	+= "count="+v;

		Comp_ID.setName(Comp_ID.getName()+":"+strTmp);

	}

	private void makeImageNtHeader(TreeItem<WinPE32TreeTableRecord> root, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_NT_HEADER_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		String notes	= "";

		//IMAGE_NT_HEADER
		name		= "IMAGE_NT_HEADER";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_NT_HEADER_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_NT_HEADERNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_NT_HEADER					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_NT_HEADERItem 	= new TreeItem<>(IMAGE_NT_HEADER);
//		IMAGE_NT_HEADERItem.setExpanded(true);
		root.getChildren().add(IMAGE_NT_HEADERItem);


		//0x00	DWORD	Signature
		name	= "Signature";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		for(int i=offset; i<offset+size; i++){
			analysis	+= String.format("%c", data[i]);
		}
		notes		= SignatureNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Signature				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SignatureItem	= new TreeItem<>(Signature);
//		SignatureItem.setExpanded(true);
		IMAGE_NT_HEADERItem.getChildren().add(SignatureItem);


		//0x04	IMAGE_FILE_HEADER	FileHeader
		name		= "FileHeader";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= offset + beforesize;
		size		= IMAGE_FILE_HEADER_SIZE;
		value		= "";
//		for(int i=offset+size-1; i>=offset; i-- ){
//			value	+= String.format("%02X", data[i]).toUpperCase();
//		}
		analysis	= "";
		notes		= IMAGE_FILE_HEADERNotes;
		beforesize	= size;

		WinPE32TreeTableRecord FileHeader				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> FileHeaderItem	= new TreeItem<>(FileHeader);
//		FileHeaderItem.setExpanded(true);
		IMAGE_NT_HEADERItem.getChildren().add(FileHeaderItem);

		//IMAGE_FILE_HEADER作成
		IMAGE_FILE_HEADER_START_ADDR	= String.format("%08X", rawAddr);
		makeImageFileHeader(FileHeaderItem, IMAGE_FILE_HEADER_START_ADDR);


		//0x18	IMAGE_OPTIONAL_HEADER	OptionalHeader
		name		= "OptionalHeader";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= offset + beforesize;
		size		= IMAGE_OPTIONAL_HEADER_SIZE;
		value		= "";
//		for(int i=offset+size-1; i>=offset; i-- ){
//			value	+= String.format("%02X", data[i]).toUpperCase();
//		}
		analysis	= "";
		notes		= IMAGE_OPTIONAL_HEADERNotes;
		beforesize	= size;

		WinPE32TreeTableRecord OptionalHeader				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> OptionalHeaderItem	= new TreeItem<>(OptionalHeader);
//		OptionalHeaderItem.setExpanded(true);
		IMAGE_NT_HEADERItem.getChildren().add(OptionalHeaderItem);

		//IMAGE_OPTIONAL_HEADER作成
		IMAGE_OPTIONAL_HEADER_START_ADDR	= String.format("%08X", rawAddr);
		makeImageOptionalHeader(OptionalHeaderItem, IMAGE_OPTIONAL_HEADER_START_ADDR);

		//PE32+の場合IMAGE_OPTIONAL_HEADER_SIZEが違うため、IMAGE_NT_HEADER_SIZE更新
		IMAGE_NT_HEADER_SIZE = 0x04 + IMAGE_FILE_HEADER_SIZE + IMAGE_OPTIONAL_HEADER_SIZE;
		IMAGE_NT_HEADERItem.getValue().setSize(String.format("%08X", IMAGE_NT_HEADER_SIZE));


	}

	private void makeImageFileHeader(TreeItem<WinPE32TreeTableRecord> IMAGE_FILE_HEADERItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_FILE_HEADER_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//0x00	DWORD	Machine
		name	= "Machine";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		if(value.equals("0000")) {
			analysis	= "IMAGE_FILE_MACHINE_UNKNOWN(0x0000): The contents of this field are assumed to be applicable to any machine type.";
		}else if(value.equals("01D3")) {
			analysis	= "IMAGE_FILE_MACHINE_AM33(0x01D3): Matsushita AM33";
		}else if(value.equals("8664")) {
			analysis	= "IMAGE_FILE_MACHINE_AMD64(0x8664): x64";
		}else if(value.equals("01C0")) {
			analysis	= "IMAGE_FILE_MACHINE_ARM(0x01C0): ARM little endian";
		}else if(value.equals("01C4")) {
			analysis	= "IMAGE_FILE_MACHINE_ARMNT(0x01C4): ARMv7 (or higher) Thumb mode only";
		}else if(value.equals("AA64")) {
			analysis	= "IMAGE_FILE_MACHINE_ARM64(0xAA64): ARMv8 in 64-bit mode";
		}else if(value.equals("0EBC")) {
			analysis	= "IMAGE_FILE_MACHINE_EBC(0x0EBC): EFI byte code";
		}else if(value.equals("014C")){
			analysis	= "IMAGE_FILE_MACHINE_I386(0x014C): Intel 386 or later processors and compatible processors";
		}else if(value.equals("0200")) {
			analysis	= "IMAGE_FILE_MACHINE_IA64(0x0200): Intel Itanium processor family";
		}else if(value.equals("9041")) {
			analysis	= "IMAGE_FILE_MACHINE_M32R(0x9041): Mitsubishi M32R little endian";
		}else if(value.equals("0266")) {
			analysis	= "IMAGE_FILE_MACHINE_MIPS16(0x0266): MIPS16";
		}else if(value.equals("0366")) {
			analysis	= "IMAGE_FILE_MACHINE_MIPSFPU(0x0366): MIPS with FPU";
		}else if(value.equals("0466")) {
			analysis	= "IMAGE_FILE_MACHINE_MIPSFPU16(0x0466): MIPS16 with FPU";
		}else if(value.equals("01F0")) {
			analysis	= "IMAGE_FILE_MACHINE_POWERPC(0x01F0): Power PC little endian";
		}else if(value.equals("01F1")) {
			analysis	= "IMAGE_FILE_MACHINE_POWERPCFP(0x01F1): Power PC with floating point support";
		}else if(value.equals("0166")) {
			analysis	= "IMAGE_FILE_MACHINE_R4000(0x0166): MIPS little endian";
		}else if(value.equals("01A2")) {
			analysis	= "IMAGE_FILE_MACHINE_SH3(0x01A2): Hitachi SH3";
		}else if(value.equals("01A3")) {
			analysis	= "IMAGE_FILE_MACHINE_SH3DSP(0x01A3): Hitachi SH3 DSP";
		}else if(value.equals("01A6")) {
			analysis	= "IMAGE_FILE_MACHINE_SH4(0x01A6): Hitachi SH4";
		}else if(value.equals("01A8")) {
			analysis	= "IMAGE_FILE_MACHINE_SH5(0x01A8): Hitachi SH5";
		}else if(value.equals("01C2")) {
			analysis	= "IMAGE_FILE_MACHINE_THUMB(0x01C2): ARM or Thumb (\"interworking\")";
		}else if(value.equals("0169")) {
			analysis	= "IMAGE_FILE_MACHINE_WCEMIPSV2(0x0169): MIPS little-endian WCE v2";
		}
		notes		= MachineNotes;
		beforesize	= size;

		//ターゲットプラットフォーム
		targetPlatform	= value;

		WinPE32TreeTableRecord Machine					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MachineItem	= new TreeItem<>(Machine);
//		MachineItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(MachineItem);


		//0x02	WORD	NumberOfSections
		name	= "NumberOfSections";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= NumberOfSectionsNotes;
		beforesize	= size;

		//セクション数格納
		sectionCount	= getStringToInt(value, false);

		WinPE32TreeTableRecord NumberOfSections					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> NumberOfSectionsItem	= new TreeItem<>(NumberOfSections);
//		NumberOfSectionsItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(NumberOfSectionsItem);


		//0x04	DWORD	TimeDataStamp
		name	= "TimeDataStamp";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		Date date = new Date(Long.parseLong(value, 16)*1000);
		analysis	= date.toString();
		notes		= TimeDataStampNotes;
		beforesize	= size;

		WinPE32TreeTableRecord TimeDataStamp				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> TimeDataStampItem	= new TreeItem<>(TimeDataStamp);
//		TimeDataStampItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(TimeDataStampItem);


		//0x08	DWORD	PointerToSymbolTable
		name	= "PointerToSymbolTable";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= PointerToSymbolTableNotes;
		beforesize	= size;

		WinPE32TreeTableRecord PointerToSymbolTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> PointerToSymbolTableItem	= new TreeItem<>(PointerToSymbolTable);
//		PointerToSymbolTableItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(PointerToSymbolTableItem);


		//0x0c	DWORD	NumberOfSymbols
		name	= "NumberOfSymbols";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= NumberOfSymbolsNotes;
		beforesize	= size;

		WinPE32TreeTableRecord NumberOfSymbols				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> NumberOfSymbolsItem	= new TreeItem<>(NumberOfSymbols);
//		NumberOfSymbolsItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(NumberOfSymbolsItem);


		//0x10	WORD	SizeOfOptionalHeader
		name	= "SizeOfOptionalHeader";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= SizeOfOptionalHeaderNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SizeOfOptionalHeader					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeOfOptionalHeaderItem	= new TreeItem<>(SizeOfOptionalHeader);
//		SizeOfOptionalHeaderItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(SizeOfOptionalHeaderItem);

		//OPTIONAL_HEADERサイズ格納
		IMAGE_OPTIONAL_HEADER_SIZE	= getStringToInt(value, false);


		//0x12	WORD	Characteristics
		name	= "Characteristics";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		if((v & 0x0001)>0) {
			analysis	+= "IMAGE_FILE_RELOCS_STRIPPED(0x0001)\n";
		}
		if((v & 0x0002)>0) {
			analysis	+= "IMAGE_FILE_EXECUTABLE_IMAGE(0x0002)\n";
		}
		if((v & 0x0004)>0) {
			analysis	+= "IMAGE_FILE_LINE_NUMS_STRIPPED(0x0004)\n";
		}
		if((v & 0x0008)>0) {
			analysis	+= "IMAGE_FILE_LOCAL_SYMS_STRIPPED(0x0008)\n";
		}
		if((v & 0x0010)>0) {
			analysis	+= "IMAGE_FILE_AGGRESSIVE_WS_TRIM(0x0010)\n";
		}
		if((v & 0x0020)>0) {
			analysis	+= "IMAGE_FILE_LARGE_ADDRESS_AWARE(0x0020)\n";
		}
		if((v & 0x0080)>0) {
			analysis	+= "IMAGE_FILE_BYTES_REVERSED_LO(0x0080)\n";
		}
		if((v & 0x0100)>0) {
			analysis	+= "IMAGE_FILE_32BIT_MACHINE(0x0100)\n";
		}
		if((v & 0x0200)>0) {
			analysis	+= "IMAGE_FILE_DEBUG_STRIPPED(0x0200)\n";
		}
		if((v & 0x0400)>0) {
			analysis	+= "IMAGE_FILE_REMOVABLE_RUN_FROM_SWAP(0x0400)\n";
		}
		if((v & 0x0800)>0) {
			analysis	+= "IMAGE_FILE_NET_RUN_FROM_SWAP(0x0800)\n";
		}
		if((v & 0x1000)>0) {
			analysis	+= "IMAGE_FILE_SYSTEM(0x1000)\n";
		}
		if((v & 0x2000)>0) {
			analysis	+= "IMAGE_FILE_DLL(0x2000)\n";
		}
		if((v & 0x4000)>0) {
			analysis	+= "IMAGE_FILE_UP_SYSTEM_ONLY(0x4000)\n";
		}
		if((v & 0x8000)>0) {
			analysis	+= "IMAGE_FILE_BYTES_REVERSED_HI(0x8000)\n";
		}
		notes		= CharacteristicsNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Characteristics				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//		CharacteristicsItem.setExpanded(true);
		IMAGE_FILE_HEADERItem.getChildren().add(CharacteristicsItem);

	}

	private void makeImageOptionalHeader(TreeItem<WinPE32TreeTableRecord> IMAGE_OPTIONAL_HEADERItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_OPTIONAL_HEADER_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long lv			= 0;
		String notes	= "";

		/*
		 * Standard fields
		 */

		//0x00	WORD	Magic
		name	= "Magic";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		if(value.equals("010B")) {
			analysis	= "PE32";
		}else if(value.equals("020B")) {
			analysis	= "PE32+";
		}
		notes		= MagicNotes;
		beforesize	= size;
		magicNumber	= value;

		WinPE32TreeTableRecord Magic				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MagicItem	= new TreeItem<>(Magic);
		//MagicItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MagicItem);


		//0x02	BYTE	MajorLinkerVersion
		name	= "MajorLinkerVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= BYTE;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= MajorLinkerVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MajorLinkerVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MajorLinkerVersionItem	= new TreeItem<>(MajorLinkerVersion);
		//MajorLinkerVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MajorLinkerVersionItem);


		//0x03	BYTE	MinorLinkerVersion
		name	= "MinorLinkerVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= BYTE;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= MinorLinkerVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MinorLinkerVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MinorLinkerVersionItem	= new TreeItem<>(MinorLinkerVersion);
		//MajorLinkerVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MinorLinkerVersionItem);


		//0x04	DWORD	SizeOfCode
		name	= "SizeOfCode";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v)+" bytes";
		notes		= SizeOfCodeNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SizeOfCode				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeOfCodeItem	= new TreeItem<>(SizeOfCode);
		//SizeOfCodeItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfCodeItem);


		//0x08	DWORD	SizeOfInitializedData
		name	= "SizeOfInitializedData";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v)+" bytes";
		notes		= SizeOfInitializedDataNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SizeOfInitializedData				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeOfInitializedDataItem	= new TreeItem<>(SizeOfInitializedData);
		//SizeOfInitializedDataItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfInitializedDataItem);


		//0x0c	DWORD	SizeOfUninitializedData
		name	= "SizeOfUninitializedData";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v)+" bytes";
		notes		= SizeOfUninitializedDataNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SizeOfUninitializedData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeOfUninitializedDataItem	= new TreeItem<>(SizeOfUninitializedData);
		//SizeOfUninitializedDataItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfUninitializedDataItem);


		//0x10	DWORD	AddressOfEntryPoint
		name	= "AddressOfEntryPoint";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= AddressOfEntryPointNotes;
		beforesize	= size;

		WinPE32TreeTableRecord AddressOfEntryPoint					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> AddressOfEntryPointItem	= new TreeItem<>(AddressOfEntryPoint);
		//SAddressOfEntryPointItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(AddressOfEntryPointItem);


		//0x14	DWORD	BaseOfCode
		name	= "BaseOfCode";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= BaseOfCodeNotes;
		beforesize	= size;

		WinPE32TreeTableRecord BaseOfCode				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> BaseOfCodeItem	= new TreeItem<>(BaseOfCode);
		//BaseOfCodeItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(BaseOfCodeItem);


 		//PE32 contains BaseOfData, which is absent in PE32+, following BaseOfCode.
		if(magicNumber.equals("010B")) {	//PE32

			//0x18	DWORD	BaseOfData
			name	= "BaseOfData";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= BaseOfDataNotes;
			beforesize	= size;

			WinPE32TreeTableRecord BaseOfData				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> BaseOfDataItem	= new TreeItem<>(BaseOfData);
			//BaseOfDataItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(BaseOfDataItem);
		}


		/*
		 * Windows specific fields
		 */
		if(magicNumber.equals("010B")) {	//PE32

			//0x1c	DWORD	ImageBase
			name	= "ImageBase";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			imageBaseAddrStr	= value;
			analysis	= "";
			notes		= ImageBaseNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ImageBase				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ImageBaseItem	= new TreeItem<>(ImageBase);
			//ImageBaseItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(ImageBaseItem);

		}else if(magicNumber.equals("020B")){	//PE32+

			//0x18	ULONGLONG	ImageBase
			name	= "ImageBase";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			imageBaseAddrStr	= value;
			analysis	= "";
			notes		= ImageBaseNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ImageBase				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ImageBaseItem	= new TreeItem<>(ImageBase);
			//ImageBaseItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(ImageBaseItem);

		}


		//0x20	DWORD	SectionAlignment
		name	= "SectionAlignment";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= SectionAlignmentNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SectionAlignment					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SectionAlignmentItem	= new TreeItem<>(SectionAlignment);
		//SectionAlignmentItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SectionAlignmentItem);


		//0x24	DWORD	FileAlignment
		name	= "FileAlignment";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= FileAlignmentNotes;
		beforesize	= size;

		WinPE32TreeTableRecord FileAlignment				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> FileAlignmentItem	= new TreeItem<>(FileAlignment);
		//FileAlignmentItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(FileAlignmentItem);


		//0x28	WORD	MajorOperatingSystemVersion
		name	= "MajorOperatingSystemVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= MajorOperatingSystemVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MajorOperatingSystemVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MajorOperatingSystemVersionItem	= new TreeItem<>(MajorOperatingSystemVersion);
		//MajorOperatingSystemVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MajorOperatingSystemVersionItem);


		//0x2a	WORD	MinorOperatingSystemVersion
		name	= "MinorOperatingSystemVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= MinorOperatingSystemVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MinorOperatingSystemVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MinorOperatingSystemVersionItem	= new TreeItem<>(MinorOperatingSystemVersion);
		//MinorOperatingSystemVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MinorOperatingSystemVersionItem);


		//0x2c	WORD	MajorImageVersion
		name	= "MajorImageVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= MajorImageVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MajorImageVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MajorImageVersionItem	= new TreeItem<>(MajorImageVersion);
		//MajorImageVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MajorImageVersionItem);


		//0x2e	WORD	MinorImageVersion
		name	= "MinorImageVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= MinorImageVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MinorImageVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MinorImageVersionItem	= new TreeItem<>(MinorImageVersion);
		//MinorImageVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MinorImageVersionItem);


		//0x30	WORD	MajorSubSystemVersion
		name	= "MajorSubSystemVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= MajorSubSystemVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MajorSubSystemVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MajorSubSystemVersionItem	= new TreeItem<>(MajorSubSystemVersion);
		//MajorSubSystemVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MajorSubSystemVersionItem);


		//0x32	WORD	MinorSubSystemVersion
		name	= "MinorSubSystemVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= MinorSubSystemVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MinorSubSystemVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MinorSubSystemVersionItem	= new TreeItem<>(MinorSubSystemVersion);
		//MinorSubSystemVersionItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(MinorSubSystemVersionItem);


		//0x34	DWORD	Win32VersionValue
		name	= "Win32VersionValue";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= Win32VersionValueNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Win32VersionValue				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> Win32VersionValueItem	= new TreeItem<>(Win32VersionValue);
		//Win32VersionValueItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(Win32VersionValueItem);


		//0x38	DWORD	SizeOfImage
		name	= "SizeOfImage";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= SizeOfImageNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SizeOfImage					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeOfImageItem	= new TreeItem<>(SizeOfImage);
		//SizeOfImageItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfImageItem);


		//0x3c	DWORD	SizeOfHeaders
		name	= "SizeOfHeaders";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		analysis	= "";
		notes		= SizeOfHeadersNotes;
		beforesize	= size;

		WinPE32TreeTableRecord SizeOfHeaders				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeOfHeadersItem	= new TreeItem<>(SizeOfHeaders);
		//SizeOfHeadersItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfHeadersItem);


		//0x40	DWORD	CheckSum
		name	= "CheckSum";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= CheckSumNotes;
		beforesize	= size;

		WinPE32TreeTableRecord CheckSum				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> CheckSumItem	= new TreeItem<>(CheckSum);
		//CheckSumItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(CheckSumItem);


		//0x44	WORD	Subsystem
		name	= "Subsystem";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		if(v == 0) {
			analysis	= "IMAGE_SUBSYSTEM_UNKNOWN(0): An unknown subsystem";
		}else if (v == 1) {
			analysis	= "IMAGE_SUBSYSTEM_NATIVE(1): Device drivers and native Windows process";
		}else if (v == 2) {
			analysis	= "IMAGE_SUBSYSTEM_WINDOWS_GUI(2): The Windows graphical user interface (GUI) subsystem";
		}else if (v == 3) {
			analysis	= "IMAGE_SUBSYSTEM_WINDOWS_CUI(3): The Windows character subsystem";
		}else if (v == 7) {
			analysis	= "IMAGE_SUBSYSTEM_POSIX_CUI(7): The Posix character subsystem";
		}else if (v == 9) {
			analysis	= "IMAGE_SUBSYSTEM_WINDOWS_CE_GUI(9): Windows CE";
		}else if (v == 10) {
			analysis	= "IMAGE_SUBSYSTEM_EFI_APPLICATION(10): An Extensible Firmware Interface (EFI) application";
		}else if (v == 11) {
			analysis	= "IMAGE_SUBSYSTEM_EFI_BOOT_ SERVICE_DRIVER(11): An EFI driver with boot services";
		}else if (v == 12) {
			analysis	= "IMAGE_SUBSYSTEM_EFI_RUNTIME_DRIVER(12): An EFI driver with run-time services";
		}else if (v == 13) {
			analysis	= "IMAGE_SUBSYSTEM_EFI_ROM(13): An EFI ROM image";
		}else if (v == 14) {
			analysis	= "IMAGE_SUBSYSTEM_XBOX(14): XBOX";
		}
		notes		= SubsystemNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Subsystem				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SubsystemItem	= new TreeItem<>(Subsystem);
		//SubsystemItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(SubsystemItem);


		//0x46	WORD	DllCharacteristics
		name	= "DllCharacteristics";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		if((v & 0x0040)>0) {
			analysis	+= "IMAGE_DLL_CHARACTERISTICS_DYNAMIC_BASE(0x0040)\n";
		}else if((v & 0x0080)>0) {
			analysis	+= "IMAGE_DLL_CHARACTERISTICS_FORCE_INTEGRITY(0x0080)\n";
		}else if((v & 0x0100)>0) {
			analysis	+= "IMAGE_DLL_CHARACTERISTICS_NX_COMPAT(0x0100)\n";
		}else if((v & 0x0200)>0) {
			analysis	+= "IMAGE_DLLCHARACTERISTICS_NO_ISOLATION(0x0200)\n";
		}else if((v & 0x0400)>0) {
			analysis	+= "IMAGE_DLLCHARACTERISTICS_NO_SEH(0x0400)\n";
		}else if((v & 0x0800)>0) {
			analysis	+= "IMAGE_DLLCHARACTERISTICS_NO_BIND(0x0800)\n";
		}else if((v & 0x2000)>0) {
			analysis	+= "IMAGE_DLLCHARACTERISTICS_WDM_DRIVER(0x2000)\n";
		}else if((v & 0x8000)>0) {
			analysis	+= "IMAGE_DLLCHARACTERISTICS_TERMINAL_SERVER_AWARE(0x8000)\n";
		}
		notes		= DllCharacteristicsNotes;
		beforesize	= size;

		WinPE32TreeTableRecord DllCharacteristics				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DllCharacteristicsItem	= new TreeItem<>(DllCharacteristics);
		//DllCharacteristicsItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(DllCharacteristicsItem);


		if(magicNumber.equals("010B")) {	//PE32

			//0x48	DWORD	SizeOfStackReserve
			name	= "SizeOfStackReserve";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= SizeOfStackReserveNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfStackReserve				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfStackReserveItem	= new TreeItem<>(SizeOfStackReserve);
			//SizeOfStackReserveItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfStackReserveItem);


			//0x4c	DWORD	SizeOfStackCommit
			name	= "SizeOfStackCommit";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= SizeOfStackCommitNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfStackCommit				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfStackCommitItem	= new TreeItem<>(SizeOfStackCommit);
			//SizeOfStackCommitItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfStackCommitItem);


			//0x50	DWORD	SizeOfHeapReserve
			name	= "SizeOfHeapReserve";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= SizeOfHeapReserveNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfHeapReserve				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfHeapReserveItem	= new TreeItem<>(SizeOfHeapReserve);
			//SizeOfHeapReserveItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfHeapReserveItem);


			//0x54	DWORD	SizeOfHeapCommit
			name	= "SizeOfHeapCommit";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= SizeOfHeapCommitNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfHeapCommit				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfHeapCommitItem	= new TreeItem<>(SizeOfHeapCommit);
			//SizeOfHeapCommitItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfHeapCommitItem);


		}else if(magicNumber.equals("020B")){	//PE32+

			//0x48	ULONGLONG	SizeOfStackReserve
			name	= "SizeOfStackReserve";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			lv			= getStringToLong(value, false);
			analysis	= String.valueOf(lv)+" bytes";
			notes		= SizeOfStackReserveNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfStackReserve				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfStackReserveItem	= new TreeItem<>(SizeOfStackReserve);
			//SizeOfStackReserveItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfStackReserveItem);


			//0x50	ULONGLONG	SizeOfStackCommit
			name	= "SizeOfStackCommit";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			lv			= getStringToLong(value, false);
			analysis	= String.valueOf(lv)+" bytes";
			notes		= SizeOfStackCommitNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfStackCommit				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfStackCommitItem	= new TreeItem<>(SizeOfStackCommit);
			//SizeOfStackCommitItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfStackCommitItem);


			//0x58	ULONGLONG	SizeOfHeapReserve
			name	= "SizeOfHeapReserve";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			lv			= getStringToLong(value, false);
			analysis	= String.valueOf(lv)+" bytes";
			notes		= SizeOfHeapReserveNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfHeapReserve				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfHeapReserveItem	= new TreeItem<>(SizeOfHeapReserve);
			//SizeOfHeapReserveItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfHeapReserveItem);


			//0x60	ULONGLONG	SizeOfHeapCommit
			name	= "SizeOfHeapCommit";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			lv			= getStringToLong(value, false);
			analysis	= String.valueOf(lv)+" bytes";
			notes		= SizeOfHeapCommitNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SizeOfHeapCommit				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfHeapCommitItem	= new TreeItem<>(SizeOfHeapCommit);
			//SizeOfHeapCommitItem.setExpanded(true);
			IMAGE_OPTIONAL_HEADERItem.getChildren().add(SizeOfHeapCommitItem);


		}

		//0x58/0x68	DWORD	LoaderFlags
		name	= "LoaderFlags";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= LoaderFlagsNotes;
		beforesize	= size;

		WinPE32TreeTableRecord LoaderFlags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> LoaderFlagsItem	= new TreeItem<>(LoaderFlags);
		//LoaderFlagsItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(LoaderFlagsItem);


		//0x5c/0x6c	DWORD	NumberOfRvaAndSizes
		name	= "NumberOfRvaAndSizes";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v);
		notes		= NumberOfRvaAndSizesNotes;
		beforesize	= size;

		WinPE32TreeTableRecord NumberOfRvaAndSizes					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> NumberOfRvaAndSizesItem	= new TreeItem<>(NumberOfRvaAndSizes);
		//NumberOfRvaAndSizesItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(NumberOfRvaAndSizesItem);


		/*
		 * Data directories
		 */
		//0x60/0x70	IMAGE_DATA_DIRECTORY	DataDirectory[16]
		name	= "DataDirectory[16]";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= IMAGE_DATA_DIRECTORY_SIZE*16;
		value	= "";
		analysis	= "";
		notes		= DataDirectoryNotes;
		beforesize	= size;

		WinPE32TreeTableRecord DataDirectory				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DataDirectoryItem	= new TreeItem<>(DataDirectory);
		//DataDirectoryItem.setExpanded(true);
		IMAGE_OPTIONAL_HEADERItem.getChildren().add(DataDirectoryItem);


		//IMAGE_DIRECTORY_ENTRY_EXPORT
		IMAGE_DIRECTORY_ENTRY_EXPORT_START_ADDR			= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*0).toUpperCase();
		makeImageDirectoryEntryExport(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_EXPORT_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_IMPORT
		IMAGE_DIRECTORY_ENTRY_IMPORT_START_ADDR			= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*1).toUpperCase();
		makeImageDirectoryEntryImport(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_IMPORT_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_RESOURCE
		IMAGE_DIRECTORY_ENTRY_RESOURCE_START_ADDR		= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*2).toUpperCase();
		makeImageDirectoryEntryResource(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_RESOURCE_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_EXCEPTION
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_START_ADDR		= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*3).toUpperCase();
		makeImageDirectoryEntryException(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_EXCEPTION_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_SECURITY
		IMAGE_DIRECTORY_ENTRY_SECURITY_START_ADDR		= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*4).toUpperCase();
		makeImageDirectoryEntrySecurity(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_SECURITY_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_BASERELOC
		IMAGE_DIRECTORY_ENTRY_BASERELOC_START_ADDR		= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*5).toUpperCase();
		makeImageDirectoryEntryBasereloc(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_BASERELOC_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_DEBUG
		IMAGE_DIRECTORY_ENTRY_DEBUG_START_ADDR			= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*6).toUpperCase();
		makeImageDirectoryEntryDebug(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_DEBUG_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_ARCHITECTURE
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_START_ADDR		= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*7).toUpperCase();
		makeImageDirectoryEntryArchitecture(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_GLOBALPTR
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_START_ADDR		= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*8).toUpperCase();
		makeImageDirectoryEntryGlobalptr(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_GLOBALPTR_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_TLS
		IMAGE_DIRECTORY_ENTRY_TLS_START_ADDR			= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*9).toUpperCase();
		makeImageDirectoryEntryTls(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_TLS_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_START_ADDR	= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*10).toUpperCase();
		makeImageDirectoryEntryLoadConfig(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_START_ADDR	= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*11).toUpperCase();
		makeImageDirectoryEntryBoundImport(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_IAT
		IMAGE_DIRECTORY_ENTRY_IAT_START_ADDR			= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*12).toUpperCase();
		makeImageDirectoryEntryIat(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_IAT_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_START_ADDR	= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*13).toUpperCase();
		makeImageDirectoryEntryDelayImport(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_START_ADDR);


		//IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_START_ADDR	= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*14).toUpperCase();
		makeImageDirectoryEntryComDescriptor(DataDirectoryItem, IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_START_ADDR);

		//16番目は予約のため、0

		//IMAGE_SECTION_HEADER開始アドレス格納
		IMAGE_SECTION_HEADER_START_ADDR	= String.format("%08X", rawAddr+IMAGE_DATA_DIRECTORY_SIZE*16).toUpperCase();

	}

	private void makeImageDirectoryEntryExport(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_EXPORT
		name		= "IMAGE_DIRECTORY_ENTRY_EXPORT";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_EXPORTNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_EXPORT					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_EXPORTItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_EXPORT);
//		IMAGE_DIRECTORY_ENTRY_EXPORTItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_EXPORTItem);

		//Item取得
		IMAGE_DIRECTORY_ENTRY_EXPORT_ITEM	= IMAGE_DIRECTORY_ENTRY_EXPORTItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_EXPORTVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_EXPORT_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_EXPORTItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_EXPORTSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_EXPORT_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_EXPORTItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryImport(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_IMPORT
		name		= "IMAGE_DIRECTORY_ENTRY_IMPORT";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_IMPORTNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_IMPORT					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_IMPORTItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_IMPORT);
//		IMAGE_DIRECTORY_ENTRY_IMPORTItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_IMPORTItem);

		//Item取得
		IMAGE_DIRECTORY_ENTRY_IMPORT_ITEM	= IMAGE_DIRECTORY_ENTRY_IMPORTItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_IMPORTVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_IMPORT_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_IMPORTItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_IMPORTSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_IMPORT_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_IMPORTItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryResource(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_RESOURCE
		name		= "IMAGE_DIRECTORY_ENTRY_RESOURCE";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_RESOURCENotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_RESOURCE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_RESOURCEItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_RESOURCE);
//		IMAGE_DIRECTORY_ENTRY_RESOURCEItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_RESOURCEItem);

		//Item取得
		IMAGE_DIRECTORY_ENTRY_RESOURCE_ITEM	= IMAGE_DIRECTORY_ENTRY_RESOURCEItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_RESOURCEVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_RESOURCEItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_RESOURCESizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_RESOURCEItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryException(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_EXCEPTION
		name		= "IMAGE_DIRECTORY_ENTRY_EXCEPTION";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_EXCEPTIONNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_EXCEPTION					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_EXCEPTIONItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_EXCEPTION);
//		IMAGE_DIRECTORY_ENTRY_EXCEPTIONItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_EXCEPTIONItem);

		//Item取得
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_ITEM	= IMAGE_DIRECTORY_ENTRY_EXCEPTIONItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_EXCEPTIONVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_EXCEPTIONItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_EXCEPTIONSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_EXCEPTIONItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntrySecurity(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_SECURITY
		name		= "IMAGE_DIRECTORY_ENTRY_SECURITY";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_SECURITYNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_SECURITY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_SECURITYItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_SECURITY);
//		IMAGE_DIRECTORY_ENTRY_SECURITYItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_SECURITYItem);

		//Item取得
		IMAGE_DIRECTORY_ENTRY_SECURITY_ITEM	= IMAGE_DIRECTORY_ENTRY_SECURITYItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_SECURITYVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_SECURITY_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_SECURITYItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_SECURITYSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_SECURITY_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_SECURITYItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryBasereloc(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_BASERELOC
		name		= "IMAGE_DIRECTORY_ENTRY_BASERELOC";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_BASERELOCNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_BASERELOC					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_BASERELOCItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_BASERELOC);
//		IMAGE_DIRECTORY_ENTRY_BASERELOCItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_BASERELOCItem);

		//Item取得
		IMAGE_DIRECTORY_ENTRY_BASERELOC_ITEM	= IMAGE_DIRECTORY_ENTRY_BASERELOCItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_BASERELOCVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_BASERELOCItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_BASERELOCSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_BASERELOCItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryDebug(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_DEBUG
		name		= "IMAGE_DIRECTORY_ENTRY_DEBUG";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_DEBUGNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_DEBUG					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_DEBUGItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_DEBUG);
//		IMAGE_DIRECTORY_ENTRY_DEBUGItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_DEBUGItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_DEBUG_ITEM	= IMAGE_DIRECTORY_ENTRY_DEBUGItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_DEBUGVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_DEBUG_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_DEBUGItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_DEBUGSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_DEBUG_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_DEBUGItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryArchitecture(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_ARCHITECTURE
		name		= "IMAGE_DIRECTORY_ENTRY_ARCHITECTURE";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_ARCHITECTURENotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_ARCHITECTURE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_ARCHITECTUREItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_ARCHITECTURE);
//		IMAGE_DIRECTORY_ENTRY_ARCHITECTUREItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_ARCHITECTUREItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_ITEM	= IMAGE_DIRECTORY_ENTRY_ARCHITECTUREItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_ARCHITECTUREVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_ARCHITECTUREItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_ARCHITECTURESizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_ARCHITECTURE_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_ARCHITECTUREItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryGlobalptr(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_GLOBALPTR
		name		= "IMAGE_DIRECTORY_ENTRY_GLOBALPTR";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_GLOBALPTRNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_GLOBALPTR					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_GLOBALPTRItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_GLOBALPTR);
//		IMAGE_DIRECTORY_ENTRY_GLOBALPTRItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_GLOBALPTRItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_ITEM	= IMAGE_DIRECTORY_ENTRY_GLOBALPTRItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_GLOBALPTRVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_GLOBALPTRItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_GLOBALPTRSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_GLOBALPTR_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_GLOBALPTRItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryTls(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_TLS
		name		= "IMAGE_DIRECTORY_ENTRY_TLS";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_TLSNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_TLS				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_TLSItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_TLS);
//		IMAGE_DIRECTORY_ENTRY_TLSItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_TLSItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_TLS_ITEM	= IMAGE_DIRECTORY_ENTRY_TLSItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_TLSVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_TLS_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_TLSItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_TLSSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_TLS_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_TLSItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryLoadConfig(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG
		name		= "IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG);
//		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_ITEM	= IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIGItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryBoundImport(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT
		name		= "IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT);
//		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_ITEM	= IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORT_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_BOUND_IMPORTItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryIat(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_IAT
		name		= "IMAGE_DIRECTORY_ENTRY_IAT";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_IATNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_IAT				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_IATItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_IAT);
//		IMAGE_DIRECTORY_ENTRY_IATItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_IATItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_IAT_ITEM	= IMAGE_DIRECTORY_ENTRY_IATItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_IATVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_IAT_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_IATItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_IATSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_IATItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryDelayImport(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT
		name		= "IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT);
//		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_ITEM	= IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORTItem.getChildren().add(SizeItem);

	}

	private void makeImageDirectoryEntryComDescriptor(TreeItem<WinPE32TreeTableRecord> DataDirectoryItem, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得
		int dataSize	= IMAGE_DATA_DIRECTORY_SIZE;
		byte[] data		= getBintableBytes(startAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= startAddr;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis = "";
		int v			= 0;
		String notes	= "";

		//IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR
		name		= "IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		offset		= 0x0;
		size		= IMAGE_DATA_DIRECTORY_SIZE;
		value		= "";
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORNotes;
		beforesize	= 0;

		WinPE32TreeTableRecord IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORItem 	= new TreeItem<>(IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR);
//		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORItem.setExpanded(true);
		DataDirectoryItem.getChildren().add(IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORItem);

		//Item保存
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_ITEM	= IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORItem;


		//0x00	DWORD	VirtualAddress
		name	= "VirtualAddress";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORVirtualAddressNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RVA	= value;

		WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//		VirtualAddressItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORItem.getChildren().add(VirtualAddressItem);


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		offset	= offset + beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= String.valueOf(v) + " bytes";
		notes		= IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORSizeNotes;
		beforesize	= size;
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTOR_RVA_SIZE	= v;

		WinPE32TreeTableRecord Size				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		IMAGE_DIRECTORY_ENTRY_COM_DESCRIPTORItem.getChildren().add(SizeItem);

	}

	private void makeImageSectionHeader(TreeItem<WinPE32TreeTableRecord> root, String strStartAddr) {

		//開始アドレス取得
		int startAddr	= getStringToInt(strStartAddr, false);

		//データ取得用変数
		int dataSize	= IMAGE_SECTION_HRADER_SIZE;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		Section	section	= null;

		//セクション情報
		String sectionName					= "";
		String sectionVirtualAddress		= "";
		int sectionVirtualSize				= 0;
		int sectionSizeOfRawData			= 0;
		String sectionPointerToRawData		= "";
		String sectionPointerToRelocations	= "";
		String sectionPointerToLinenumbers	= "";
		int sectionNumberOfRelocations		= 0;
		int sectionNumberOfLinenumbers		= 0;
		int characteristics					= 0;

		sectionList	= new ArrayList<Section>();

		for(int count=0; count<sectionCount; count++) {

			//IMAGE_SECTION_HEADER
			name		= "IMAGE_SECTION_HEADER";
			rawAddr		= startAddr + IMAGE_SECTION_HRADER_SIZE*count;
			raw			= rawAddr;
			offset		= 0x0;
			size		= IMAGE_SECTION_HRADER_SIZE;
			value		= "";
			analysis	= "";
			notes		= IMAGE_SECTION_HEADERNotes;
			beforesize	= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, dataSize);

			WinPE32TreeTableRecord IMAGE_SECTION_HEADER					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> IMAGE_SECTION_HEADERItem 	= new TreeItem<>(IMAGE_SECTION_HEADER);
//			IMAGE_SECTION_HEADERItem.setExpanded(true);
			root.getChildren().add(IMAGE_SECTION_HEADERItem);


			//0x00	Byte	Name
			name	= "Name";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= BYTE*IMAGE_SIZEOF_SHORT_NAME;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			for(int i=offset; i<offset+size; i++){
				analysis	+= String.format("%c", data[i]);
			}
			notes		= IMAGE_SECTION_HEADERNameNotes;
			beforesize	= size;
			sectionName	= analysis;
			section		= new Section(analysis);

			//セクション名再設定
			IMAGE_SECTION_HEADER.setName("IMAGE_SECTION_HEADER"+"("+analysis+")");

			WinPE32TreeTableRecord Name				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NameItem	= new TreeItem<>(Name);
			//NameItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(NameItem);


			//0x08	DWORD	VirtualSize
			name	= "VirtualSize";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= IMAGE_SECTION_HEADERVirtualSizeNotes;
			beforesize	= size;
			sectionVirtualSize	= v;
			section.setStrVirtualSize(value);
			section.setVirtualSize(v);

			WinPE32TreeTableRecord VirtualSize					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> VirtualSizeItem	= new TreeItem<>(VirtualSize);
			//VirtualSizeItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(VirtualSizeItem);


			//0x0c	DWORD	VirtualAddress
			name	= "VirtualAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= IMAGE_SECTION_HEADERVirtualAddressNotes;
			beforesize	= size;
			sectionVirtualAddress	= value;
			section.setStrVirtualAddress(value);

			WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
			//VirtualAddressItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(VirtualAddressItem);


			//0x10	DWORD	SizeOfRawData
			name	= "SizeOfRawData";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";;
			notes		= IMAGE_SECTION_HEADERSizeOfRawDataNotes;
			beforesize	= size;
			sectionSizeOfRawData	= v;
			section.setStrRawSize(value);
			section.setRawSize(v);

			WinPE32TreeTableRecord SizeOfRawData				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SizeOfRawDataItem	= new TreeItem<>(SizeOfRawData);
			//SizeOfRawDataItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(SizeOfRawDataItem);


			//0x14	DWORD	PointerToRawData
			name	= "PointerToRawData";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= IMAGE_SECTION_HEADERPointerToRawDataNotes;
			beforesize	= size;
			sectionPointerToRawData	= value;
			section.setStrRawAddress(value);

			WinPE32TreeTableRecord PointerToRawData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PointerToRawDataItem	= new TreeItem<>(PointerToRawData);
			//PointerToRawDataItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(PointerToRawDataItem);


			//0x18	DWORD	PointerToRelocations
			name	= "PointerToRelocations";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= IMAGE_SECTION_HEADERPointerToRelocationsNotes;
			beforesize	= size;
			sectionPointerToRelocations	= value;

			WinPE32TreeTableRecord PointerToRelocations					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PointerToRelocationsItem	= new TreeItem<>(PointerToRelocations);
			//PointerToRelocationsItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(PointerToRelocationsItem);


			//0x1c	DWORD	PointerToLinenumbers
			name	= "PointerToLinenumbers";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= IMAGE_SECTION_HEADERPointerToLinenumbersNotes;
			beforesize	= size;
			sectionPointerToLinenumbers	= value;

			WinPE32TreeTableRecord PointerToLinenumbers					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PointerToLinenumbersItem	= new TreeItem<>(PointerToLinenumbers);
			//PointerToLinenumbersItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(PointerToLinenumbersItem);


			//0x20	WORD	NumberOfRelocations
			name	= "NumberOfRelocations";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v);
			notes		= IMAGE_SECTION_HEADERNumberOfRelocationsNotes;
			beforesize	= size;
			sectionNumberOfRelocations	= v;

			WinPE32TreeTableRecord NumberOfRelocations					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NumberOfRelocationsItem	= new TreeItem<>(NumberOfRelocations);
			//NumberOfRelocationsItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(NumberOfRelocationsItem);


			//0x22	WORD	NumberOfLinenumbers
			name	= "NumberOfLinenumbers";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v);
			notes		= IMAGE_SECTION_HEADERNumberOfLinenumbersNotes;
			beforesize	= size;
			sectionNumberOfLinenumbers	= v;

			WinPE32TreeTableRecord NumberOfLinenumbers					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NumberOfLinenumbersItem	= new TreeItem<>(NumberOfLinenumbers);
			//NumberOfLinenumbersItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(NumberOfLinenumbersItem);


			//0x24	DWORD	Characteristics
			name	= "Characteristics";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	= offset + beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			characteristics = v;
			if((v & 0x00000008)!=0) {
				analysis	+= "IMAGE_SCN_TYPE_NO_PAD(0x00000008)\n";
			}
			if((v & 0x00000020)!=0) {
				analysis	+= "IMAGE_SCN_CNT_CODE(0x00000020)\n";
			}
			if((v & 0x00000040)!=0) {
				analysis	+= "IMAGE_SCN_CNT_INITIALIZED_DATA(0x00000040)\n";
			}
			if((v & 0x00000080)!=0) {
				analysis	+= "IMAGE_SCN_CNT_UNINITIALIZED_DATA(0x00000080)\n";
			}
			if((v & 0x00000100)!=0) {
				analysis	+= "IMAGE_SCN_LNK_OTHER(0x00000100)\n";
			}
			if((v & 0x00000200)!=0) {
				analysis	+= "IMAGE_SCN_LNK_INFO(0x00000200)\n";
			}
			if((v & 0x00000800)!=0) {
				analysis	+= "IMAGE_SCN_LNK_REMOVE(0x00000800)\n";
			}
			if((v & 0x00001000)!=0) {
				analysis	+= "IMAGE_SCN_LNK_COMDAT(0x00001000)\n";
			}
			if((v & 0x00008000)!=0) {
				analysis	+= "IMAGE_SCN_GPREL(0x00008000)\n";
			}
			if((v & 0x00020000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_16BIT(0x00020000)\n";
			}
			if((v & 0x00100000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_1BYTES(0x00100000)\n";
			}
			if((v & 0x00200000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_2BYTES(0x00200000)\n";
			}
			if((v & 0x00300000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_4BYTES(0x00300000)\n";
			}
			if((v & 0x00400000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_8BYTES(0x00400000)\n";
			}
			if((v & 0x00500000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_16BYTES(0x00500000)\n";
			}
			if((v & 0x00600000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_32BYTES(0x00600000)\n";
			}
			if((v & 0x00700000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_64BYTES(0x00700000)\n";
			}
			if((v & 0x00800000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_128BYTES(0x00800000)\n";
			}
			if((v & 0x00900000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_256BYTES(0x00900000)\n";
			}
			if((v & 0x00A00000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_512BYTES(0x00A00000)\n";
			}
			if((v & 0x00B00000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_1024BYTES(0x00B00000)\n";
			}
			if((v & 0x00C00000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_2048BYTES(0x00C00000)\n";
			}
			if((v & 0x00D00000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_4096BYTES(0x00D00000)\n";
			}
			if((v & 0x00E00000)!=0) {
				analysis	+= "IMAGE_SCN_ALIGN_8192BYTES(0x00E00000)\n";
			}
			if((v & 0x01000000)!=0) {
				analysis	+= "IMAGE_SCN_LNK_NRELOC_OVFL(0x01000000)\n";
			}
			if((v & 0x02000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_DISCARDABLE(0x02000000)\n";
			}
			if((v & 0x04000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_NOT_CACHED(0x04000000)\n";
			}
			if((v & 0x08000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_NOT_PAGED(0x08000000)\n";
			}
			if((v & 0x10000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_SHARED(0x10000000)\n";
			}
			if((v & 0x20000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_EXECUTE(0x20000000)\n";
			}
			if((v & 0x40000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_READ(0x40000000)\n";
			}
			if((v & 0x80000000)!=0) {
				analysis	+= "IMAGE_SCN_MEM_WRITE(0x80000000)\n";
			}
			notes		= IMAGE_SECTION_HEADERCharacteristicsNotes;
			beforesize	= size;
			section.setCharacteristics(characteristics);

			WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
			//CharacteristicsItem.setExpanded(true);
			IMAGE_SECTION_HEADERItem.getChildren().add(CharacteristicsItem);

			//セクション情報保存
			section.setDiff();
			sectionList.add(section);

			//SectionData作成
			if(sectionSizeOfRawData != 0 && !sectionPointerToRawData.equals("00000000")) {
				TreeItem<WinPE32TreeTableRecord> sectionDataItem	= makeSectionData(root, sectionName, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, sectionPointerToRelocations, sectionPointerToLinenumbers, sectionNumberOfRelocations, sectionNumberOfLinenumbers, characteristics);
				section.setSectionDataItem(sectionDataItem);
			}
		}


		//SectionData終了からファイル末尾までの情報をリストに追加
		int lastLineno	= binTableRecordList.size()-1;
		int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();

		//REMAINING_DATA
		name		= "REMAINING_DATA";
		rawAddr		= getStringToInt(sectionPointerToRawData, false)+sectionSizeOfRawData;
		raw			= rawAddr;
		offset		= 0x0;
		size		= lastLineno*16+lastByteNum-(getStringToInt(sectionPointerToRawData, false)+sectionSizeOfRawData);
		if(size<0){
			size	= 0;
		}
		value		= "";
		analysis	= "";
		notes		= REMAINING_DATANotes;
		beforesize	= 0;

		//残りデータがあれば追加
		if(size>0){
			WinPE32TreeTableRecord REMAINING_DATA					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> REMAINING_DATAItem 	= new TreeItem<>(REMAINING_DATA);
//			REMAINING_DATAItem.setExpanded(true);
			root.getChildren().add(REMAINING_DATAItem);
		}


		//残りデータの情報を保存
		remainingDataRawAddr	= String.format("%08X", raw).toUpperCase();
		reaminingDataRawSize	= size;

//		System.out.println("remainingDataRawAddr="+remainingDataRawAddr);
//		System.out.println("reaminingDataRawSize="+reaminingDataRawSize);


		//RPC_CLIENT_INTERFACE, RPC_SERVER_INTERFACE
		makeRpcClientInterfaceAndRpcServerInterface();
	}

	private TreeItem<WinPE32TreeTableRecord> makeSectionData(TreeItem<WinPE32TreeTableRecord> root, String sectionName, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, String sectionPointerToRelocations, String sectionPointerToLinenumbers, int sectionNumberOfRelocations, int sectionNumberOfLinenumbers, int characteristics) {

		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);
		int addrDiff				= startSectionRVA - startSectionRawAddr;

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//SECTION_DATA
		name		= "SECTION_DATA"+"("+sectionName+")";
		rawAddr		= startSectionRawAddr;
		raw			= rawAddr;
		rva			= startSectionRVA;
		offset		= 0x0;
		size		= sectionSizeOfRawData;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= SECTION_DATANotes;
		beforesize	= 0;

		WinPE32TreeTableRecord SECTION_DATA					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SECTION_DATAItem 	= new TreeItem<>(SECTION_DATA);
//		SECTION_DATAItem.setExpanded(true);
		root.getChildren().add(SECTION_DATAItem);

		return SECTION_DATAItem;
	}

	private void makeRpcClientInterfaceAndRpcServerInterface() {

		Section section				= null;
		String sectionName			= "";
		String strVirtualAddress	= "";
		String strVirtualSize		= "";
		String strRawAddress		= "";
		String strRawSize			= "";
		int virtualAddress			= 0;
		int virtualSize				= 0;
		int rawAddress				= 0;
		int rawSize					= 0;
		int characteristics 		= 0;
		TreeItem<WinPE32TreeTableRecord> sectionDataItem	= null;


		for(int k=0; k<sectionList.size(); k++) {
			section	= sectionList.get(k);

			sectionName			= section.getName();
			strVirtualAddress	= section.getStrVirtualAddress();
			strVirtualSize		= section.getStrVirtualSize();
			strRawAddress		= section.getStrRawAddress();
			strRawSize			= section.getStrRawSize();
			virtualAddress		= section.getVirtualAddress();
			virtualSize			= section.getVirtualSize();
			rawAddress			= section.getRawAddress();
			rawSize				= section.getRawSize();
			characteristics 	= section.getCharacteristics();
			sectionDataItem		= section.getSectionDataItem();

			sectionName = sectionName.replaceAll("\\x00", "");

			if((characteristics&0x40000000)>0 && sectionName.equals(".rdata")) {	// IMAGE_SCN_MEM_READ(0x40000000) and .rdata
				//データ取得
				byte[] data	= getBintableBytes(rawAddress, rawSize);
				int pos		= 0;

				if(magicNumber.equals("010B")) {	//PE32

				}else if(magicNumber.equals("020B")){	//PE32+
					// DCE_TransferSyntax 8A885D04-1CEB-11C9-9FE8-08002B104860
					byte[] guid1 = {(byte)0x04, (byte)0x5D, (byte)0x88, (byte)0x8A, (byte)0xEB, (byte)0x1C, (byte)0xC9, (byte)0x11, (byte)0x9F, (byte)0xE8, (byte)0x08, (byte)0x00, (byte)0x2B, (byte)0x10, (byte)0x48, (byte)0x60};

					// NDR64_TransferSyntax 71710533-BEBA-4937-8319-B5DBEF9CCC36
					byte[] guid2 = {(byte)0x33, (byte)0x05, (byte)0x71, (byte)0x71, (byte)0xBA, (byte)0xBE, (byte)0x37, (byte)0x49, (byte)0x83, (byte)0x19, (byte)0xB5, (byte)0xDB, (byte)0xEF, (byte)0x9C, (byte)0xCC, (byte)0x36};

					// RPC_CLIENT_INTERFACE, RPC_SERVER_INTERFACE構造体を探す
					for(int i=0; i<rawSize && (i+16)<rawSize; i+=8){
						if(!matchGuid(data, i, guid1)) {
							if(!matchGuid(data, i, guid2)){
								continue;
							}
						}

						if(i < 24) {
							continue;
						}

						if(data[i-24] != 0x60) {	// RPC_CLIENT_INTERFACE, RPC_SERVER_INTERFACE unsigned int Length = 0x60 (64bit)
							continue;
						}

						pos = i-24;

						String value	= "";
						for(int j=i+20+4+8-1; j>=i+20+4; j--){
							value	+= String.format("%02X", data[j]).toUpperCase();
						}
						long ptr		= getStringToLong(value, false);

						if(ptr == 0) {	// RPC_CLIENT_INTERFACE PRPC_DISPATCH_TABLE DispatchTable
							//RPC_CLIENT_INTERFACE作成
							makeRpcClientInterface(sectionDataItem, virtualSize, strVirtualAddress, rawSize, strRawAddress, pos);
						}else {	// RPC_SERVER_INTERFACE PRPC_DISPATCH_TABLE DispatchTable
							//RPC_SERVER_INTERFACE作成
							makeRpcServerInterface(sectionDataItem, virtualSize, strVirtualAddress, rawSize, strRawAddress, pos);
						}
					}
				}
			}
		}
	}

	private boolean matchGuid(byte[] data, int pos, byte[] guid) {
		if(data == null || guid == null || pos < 0 || pos > data.length-guid.length) {
			return false;
		}

		for(int i=0; i<guid.length; i++) {
			if(data[pos+i] != guid[i]) {
				return false;
			}
		}

		return true;
	}

	private String getBytesToGuidString(byte[] data, int pos) {
		String g1	= "";
		String g2	= "";
		String g3	= "";
		String g4	= "";
		String g5	= "";
		String guid	= "";

		if(data.length < pos + 16) {
			return guid;
		}

		g1	= String.format("%02X", data[pos+3]).toUpperCase() + String.format("%02X", data[pos+2]).toUpperCase() + String.format("%02X", data[pos+1]).toUpperCase() + String.format("%02X", data[pos]).toUpperCase();
		g2	= String.format("%02X", data[pos+5]).toUpperCase() + String.format("%02X", data[pos+4]).toUpperCase();
		g3	= String.format("%02X", data[pos+7]).toUpperCase() + String.format("%02X", data[pos+6]).toUpperCase();
		g4	= String.format("%02X", data[pos+8]).toUpperCase() + String.format("%02X", data[pos+9]).toUpperCase();
		g5	= String.format("%02X", data[pos+10]).toUpperCase() + String.format("%02X", data[pos+11]).toUpperCase() + String.format("%02X", data[pos+12]).toUpperCase() + String.format("%02X", data[pos+13]).toUpperCase() + String.format("%02X", data[pos+14]).toUpperCase() + String.format("%02X", data[pos+15]).toUpperCase();
		guid	= g1 + "-" + g2 + "-" + g3 + "-" + g4 + "-" + g5;

		return guid;
	}

	private String makeRpcSyntaxIdentifire(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);
		int addrDiff				= startSectionRVA - startSectionRawAddr;

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		String syntaxIdentifire	= "";
		String guid			= "";
		String majorVersion	= "";
		String minorVersion	= "";


		if(magicNumber.equals("010B")) {	//PE32

		}else if(magicNumber.equals("020B")){	//PE32+
			//RPC_SYNTAX_IDENTIFIER
			name		= "RPC_SYNTAX_IDENTIFIER";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x20;
			value		= "";
			analysis	= "";
			notes		= RPC_SYNTAX_IDENTIFIERNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord RPC_SYNTAX_IDENTIFIER				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RPC_SYNTAX_IDENTIFIERItem 	= new TreeItem<>(RPC_SYNTAX_IDENTIFIER);
//			RPC_SYNTAX_IDENTIFIERItem.setExpanded(true);
			item.getChildren().add(RPC_SYNTAX_IDENTIFIERItem);


			//0x00	GUID	SyntaxGUID
			name	= "SyntaxGUID";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x10;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			guid		= getBytesToGuidString(data, offset);
			analysis	+= "GUID=" + guid;
			notes		= RPC_SYNTAX_IDENTIFIER_SyntaxGUIDNotes;
			beforesize	= size;

			WinPE32TreeTableRecord SyntaxGUID					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SyntaxGUIDItem	= new TreeItem<>(SyntaxGUID);
//			SyntaxGUIDItem.setExpanded(true);
			RPC_SYNTAX_IDENTIFIERItem.getChildren().add(SyntaxGUIDItem);


			//0x10	short	SyntaxVersion.MajorVersion
			name	= "SyntaxVersion.MajorVersion";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= SHORT;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			majorVersion	+= v;
			analysis	= "";
			analysis	+= "MajorVersion=" + v;
			notes		= RPC_SYNTAX_IDENTIFIER_SyntaxVersion_MajorVersionNotes;
			beforesize	= size;

			WinPE32TreeTableRecord MajorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MajorVersionItem	= new TreeItem<>(MajorVersion);
//			MajorVersionItem.setExpanded(true);
			RPC_SYNTAX_IDENTIFIERItem.getChildren().add(MajorVersionItem);


			//0x12	short	SyntaxVersion.MinorVersion
			name	= "SyntaxVersion.MinorVersion";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= SHORT;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			minorVersion	+= v;
			analysis	= "";
			analysis	+= "MinorVersion=" + v;
			notes		= RPC_SYNTAX_IDENTIFIER_SyntaxVersion_MinorVersionNotes;
			beforesize	= size;

			WinPE32TreeTableRecord MinorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MinorVersionItem	= new TreeItem<>(MinorVersion);
//			MinorVersionItem.setExpanded(true);
			RPC_SYNTAX_IDENTIFIERItem.getChildren().add(MinorVersionItem);

			syntaxIdentifire	= "GUID="+guid+", MajorVersion="+majorVersion+", MinorVersion="+minorVersion;
		}

		return syntaxIdentifire;
	}

	private void makeRpcClientInterface(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		String tmpStr			= "";
		int pos2				= 0;
		int transferSyntaxFlag	= 0;	// 0:unknown 1:NDR 2:NDR64
		int dispatchTableCount	= 0;


		if(magicNumber.equals("010B")) {	//PE32

		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//RPC_CLIENT_INTERFACE
			name		= "RPC_CLIENT_INTERFACE";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x60;
			value		= "";
			analysis	= "";
			notes		= RPC_CLIENT_INTERFACENotes;
			beforesize	= 0;

			WinPE32TreeTableRecord RPC_CLIENT_INTERFACE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RPC_CLIENT_INTERFACEItem 	= new TreeItem<>(RPC_CLIENT_INTERFACE);
//			RPC_CLIENT_INTERFACEItem.setExpanded(true);
			item.getChildren().add(RPC_CLIENT_INTERFACEItem);


			//0x00	unsigned int	Length
			name	= "Length";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= RPC_CLIENT_INTERFACE_LengthNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Length					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> LengthItem	= new TreeItem<>(Length);
//			LengthItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(LengthItem);


			//0x04	RPC_SYNTAX_IDENTIFIER	InterfaceId
			name	= "InterfaceId";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x14;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_CLIENT_INTERFACE_InterfaceIdNotes;
			beforesize	= size;

			WinPE32TreeTableRecord InterfaceId					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> InterfaceIdItem	= new TreeItem<>(InterfaceId);
//			InterfaceIdItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(InterfaceIdItem);

			pos2	= offset;
			tmpStr	= makeRpcSyntaxIdentifire(InterfaceIdItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			InterfaceId.setAnalysis(tmpStr);
			RPC_CLIENT_INTERFACE.setName(RPC_CLIENT_INTERFACE.getName()+":"+tmpStr);


			//0x18	RPC_SYNTAX_IDENTIFIER	TransferSyntax
			name	= "TransferSyntax";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x14;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_CLIENT_INTERFACE_TransferSyntaxNotes;
			beforesize	= size;

			WinPE32TreeTableRecord TransferSyntax				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> TransferSyntaxItem	= new TreeItem<>(TransferSyntax);
//			TransferSyntaxItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(TransferSyntaxItem);

			pos2	= offset;
			tmpStr	= makeRpcSyntaxIdentifire(TransferSyntaxItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			TransferSyntax.setAnalysis(tmpStr);

			if(tmpStr.contains("8A885D04-1CEB-11C9-9FE8-08002B104860")) {	// NDR
				transferSyntaxFlag	= 1;
			}else if(tmpStr.contains("71710533-BEBA-4937-8319-B5DBEF9CCC36")) {	// NDR64
				transferSyntaxFlag	= 2;
			}else {	// unknown
				transferSyntaxFlag	= 0;
			}


			//0x2c	unsigned int	Padding1
			name	= "Padding1";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_CLIENT_INTERFACE_Padding1Notes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding1					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> Padding1Item	= new TreeItem<>(Padding1);
//			Padding1Item.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(Padding1Item);


			//0x30	PRPC_DISPATCH_TABLE	DispatchTable
			name	= "DispatchTable";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_CLIENT_INTERFACE_DispatchTableNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DispatchTable			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DispatchTableItem	= new TreeItem<>(DispatchTable);
//			DispatchTableItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(DispatchTableItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x18<=dataSize) {
				//RPC_DISPATCH_TABLE作成
				dispatchTableCount	= makeRpcDispatchTable(DispatchTableItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			}


			//0x38	ULONGLONG	RpcProtseqEndpointCount
			name	= "RpcProtseqEndpointCount";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_CLIENT_INTERFACE_RpcProtseqEndpointCountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RpcProtseqEndpointCount					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RpcProtseqEndpointCountItem	= new TreeItem<>(RpcProtseqEndpointCount);
//			RpcProtseqEndpointCountItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(RpcProtseqEndpointCountItem);


			//0x40	PRPC_PROTSEQ_ENDPOINT	RpcProtseqEndpoint
			name	= "RpcProtseqEndpoint";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_CLIENT_INTERFACE_RpcProtseqEndpointNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RpcProtseqEndpoint			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RpcProtseqEndpointItem	= new TreeItem<>(RpcProtseqEndpoint);
//			RpcProtseqEndpointItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(RpcProtseqEndpointItem);


			//0x48	RPC_MGR_EPV __RPC_FAR *	DefaultManagerEpv
			name	= "DefaultManagerEpv";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_CLIENT_INTERFACE_DefaultManagerEpvNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DefaultManagerEpv			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DefaultManagerEpvItem	= new TreeItem<>(DefaultManagerEpv);
//			DefaultManagerEpvItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(DefaultManagerEpvItem);


			//0x50	void const __RPC_FAR *	InterpreterInfo
			name	= "InterpreterInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_CLIENT_INTERFACE_InterpreterInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord InterpreterInfo					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> InterpreterInfoItem	= new TreeItem<>(InterpreterInfo);
//			InterpreterInfoItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(InterpreterInfoItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x40<=dataSize) {
				//MIDL_STUBLESS_PROXY_INFO作成
				makeMidlStublessProxyInfo(InterpreterInfoItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, transferSyntaxFlag, dispatchTableCount);
			}


			//0x58	unsigned int	Flags
			name	= "Flags";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			notes		= RPC_CLIENT_INTERFACE_FlagsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Flags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FlagsItem	= new TreeItem<>(Flags);
//			FlagsItem.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(FlagsItem);


			//0x5c	unsigned int	Padding2
			name	= "Padding2";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_CLIENT_INTERFACE_Padding2Notes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding2					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> Padding2Item	= new TreeItem<>(Padding2);
//			Padding2Item.setExpanded(true);
			RPC_CLIENT_INTERFACEItem.getChildren().add(Padding2Item);
		}
	}

	private void makeRpcServerInterface(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		String tmpStr			= "";
		int pos2				= 0;
		int transferSyntaxFlag	= 0;	// 0:unknown 1:NDR 2:NDR64
		int dispatchTableCount	= 0;


		if(magicNumber.equals("010B")) {	//PE32

		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//RPC_SERVER_INTERFACE
			name		= "RPC_SERVER_INTERFACE";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x60;
			value		= "";
			analysis	= "";
			notes		= RPC_SERVER_INTERFACENotes;
			beforesize	= 0;

			WinPE32TreeTableRecord RPC_SERVER_INTERFACE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RPC_SERVER_INTERFACEItem 	= new TreeItem<>(RPC_SERVER_INTERFACE);
//			RPC_SERVER_INTERFACEItem.setExpanded(true);
			item.getChildren().add(RPC_SERVER_INTERFACEItem);


			//0x00	unsigned int	Length
			name	= "Length";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= String.valueOf(v)+" bytes";
			notes		= RPC_SERVER_INTERFACE_LengthNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Length					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> LengthItem	= new TreeItem<>(Length);
//			LengthItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(LengthItem);


			//0x04	RPC_SYNTAX_IDENTIFIER	InterfaceId
			name	= "InterfaceId";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x14;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_SERVER_INTERFACE_InterfaceIdNotes;
			beforesize	= size;

			WinPE32TreeTableRecord InterfaceId					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> InterfaceIdItem	= new TreeItem<>(InterfaceId);
//			InterfaceIdItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(InterfaceIdItem);

			pos2	= offset;
			tmpStr	= makeRpcSyntaxIdentifire(InterfaceIdItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			InterfaceId.setAnalysis(tmpStr);
			RPC_SERVER_INTERFACE.setName(RPC_SERVER_INTERFACE.getName()+":"+tmpStr);


			//0x18	RPC_SYNTAX_IDENTIFIER	TransferSyntax
			name	= "TransferSyntax";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x14;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_SERVER_INTERFACE_TransferSyntaxNotes;
			beforesize	= size;

			WinPE32TreeTableRecord TransferSyntax				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> TransferSyntaxItem	= new TreeItem<>(TransferSyntax);
//			TransferSyntaxItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(TransferSyntaxItem);

			pos2	= offset;
			tmpStr	= makeRpcSyntaxIdentifire(TransferSyntaxItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			TransferSyntax.setAnalysis(tmpStr);

			if(tmpStr.contains("8A885D04-1CEB-11C9-9FE8-08002B104860")) {	// NDR
				transferSyntaxFlag	= 1;
			}else if(tmpStr.contains("71710533-BEBA-4937-8319-B5DBEF9CCC36")) {	// NDR64
				transferSyntaxFlag	= 2;
			}else {	// unknown
				transferSyntaxFlag	= 0;
			}


			//0x2c	unsigned int	Padding1
			name	= "Padding1";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_SERVER_INTERFACE_Padding1Notes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding1					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> Padding1Item	= new TreeItem<>(Padding1);
//			Padding1Item.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(Padding1Item);


			//0x30	PRPC_DISPATCH_TABLE	DispatchTable
			name	= "DispatchTable";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_SERVER_INTERFACE_DispatchTableNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DispatchTable			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DispatchTableItem	= new TreeItem<>(DispatchTable);
//			DispatchTableItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(DispatchTableItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x18<=dataSize) {
				//RPC_DISPATCH_TABLE作成
				dispatchTableCount	= makeRpcDispatchTable(DispatchTableItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			}


			//0x38	ULONGLONG	RpcProtseqEndpointCount
			name	= "RpcProtseqEndpointCount";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_SERVER_INTERFACE_RpcProtseqEndpointCountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RpcProtseqEndpointCount					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RpcProtseqEndpointCountItem	= new TreeItem<>(RpcProtseqEndpointCount);
//			RpcProtseqEndpointCountItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(RpcProtseqEndpointCountItem);


			//0x40	PRPC_PROTSEQ_ENDPOINT	RpcProtseqEndpoint
			name	= "RpcProtseqEndpoint";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_SERVER_INTERFACE_RpcProtseqEndpointNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RpcProtseqEndpoint			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RpcProtseqEndpointItem	= new TreeItem<>(RpcProtseqEndpoint);
//			RpcProtseqEndpointItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(RpcProtseqEndpointItem);


			//0x48	RPC_MGR_EPV __RPC_FAR *	DefaultManagerEpv
			name	= "DefaultManagerEpv";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_SERVER_INTERFACE_DefaultManagerEpvNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DefaultManagerEpv			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DefaultManagerEpvItem	= new TreeItem<>(DefaultManagerEpv);
//			DefaultManagerEpvItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(DefaultManagerEpvItem);


			//0x50	void const __RPC_FAR *	InterpreterInfo
			name	= "InterpreterInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_SERVER_INTERFACE_InterpreterInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord InterpreterInfo					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> InterpreterInfoItem	= new TreeItem<>(InterpreterInfo);
//			InterpreterInfoItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(InterpreterInfoItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x40<=dataSize) {
				//MIDL_SERVER_INFO作成
				makeMidlServerInfo(InterpreterInfoItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, transferSyntaxFlag, dispatchTableCount);
			}


			//0x58	unsigned int	Flags
			name	= "Flags";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			notes		= RPC_SERVER_INTERFACE_FlagsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Flags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FlagsItem	= new TreeItem<>(Flags);
//			FlagsItem.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(FlagsItem);


			//0x5c	unsigned int	Padding2
			name	= "Padding2";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_SERVER_INTERFACE_Padding2Notes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding2					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> Padding2Item	= new TreeItem<>(Padding2);
//			Padding2Item.setExpanded(true);
			RPC_SERVER_INTERFACEItem.getChildren().add(Padding2Item);
		}
	}

	private int makeRpcDispatchTable(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int dispatchTableCount	= 0;
		int pos2				= 0;


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//RPC_DISPATCH_TABLE
			name		= "RPC_DISPATCH_TABLE";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x18;
			value		= "";
			analysis	= "";
			notes		= RPC_DISPATCH_TABLENotes;
			beforesize	= 0;

			WinPE32TreeTableRecord RPC_DISPATCH_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RPC_DISPATCH_TABLEItem 	= new TreeItem<>(RPC_DISPATCH_TABLE);
//			RPC_DISPATCH_TABLEItem.setExpanded(true);
			item.getChildren().add(RPC_DISPATCH_TABLEItem);


			//0x00	unsigned int	DispatchTableCount
			name	= "DispatchTableCount";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			dispatchTableCount = v;
			analysis	= "";
			analysis	= String.valueOf(v);
			notes		= RPC_DISPATCH_TABLE_DispatchTableCountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DispatchTableCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DispatchTableCountItem	= new TreeItem<>(DispatchTableCount);
//			DispatchTableCountItem.setExpanded(true);
			RPC_DISPATCH_TABLEItem.getChildren().add(DispatchTableCountItem);


			//0x04	unsigned int	Padding
			name	= "Padding";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_DISPATCH_TABLE_PaddingNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PaddingItem	= new TreeItem<>(Padding);
//			PaddingItem.setExpanded(true);
			RPC_DISPATCH_TABLEItem.getChildren().add(PaddingItem);


			//0x10	RPC_DISPATCH_FUNCTION __RPC_FAR *	DispatchTable
			name	= "DispatchTable";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= RPC_DISPATCH_TABLE_DispatchTableNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DispatchTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DispatchTableItem	= new TreeItem<>(DispatchTable);
//			DispatchTableItem.setExpanded(true);
			RPC_DISPATCH_TABLEItem.getChildren().add(DispatchTableItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(dispatchTableCount>0 && pos2>0 && pos2+ULONGLONG*dispatchTableCount<=dataSize) {
				//RPC_DISPATCH_FUNCTION作成
				makeRpcDispatchFunction(DispatchTableItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount);
			}


			//0x10	LONG_PTR	Reserved
			name	= "Reserved";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= RPC_DISPATCH_TABLE_ReservedNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Reserved					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ReservedItem	= new TreeItem<>(Reserved);
//			ReservedItem.setExpanded(true);
			RPC_DISPATCH_TABLEItem.getChildren().add(ReservedItem);
		}

		return dispatchTableCount;
	}

	private void makeRpcDispatchFunction(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int dispatchTableCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//RPC_DISPATCH_FUNCTION
			name		= "RPC_DISPATCH_FUNCTION";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= ULONGLONG*dispatchTableCount;
			value		= "";
			analysis	= "";
			notes		= RPC_DISPATCH_FUNCTIONNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord RPC_DISPATCH_FUNCTION				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RPC_DISPATCH_FUNCTIONItem 	= new TreeItem<>(RPC_DISPATCH_FUNCTION);
//			RPC_DISPATCH_FUNCTIONItem.setExpanded(true);
			item.getChildren().add(RPC_DISPATCH_FUNCTIONItem);

			for(int j=0; j<dispatchTableCount; j++) {
				//0xXX	__RPC_FAR * RPC_DISPATCH_FUNCTION
				name	= "RPC_DISPATCH_FUNCTION["+j+"]";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= RPC_DISPATCH_FUNCTIONNotes;
				beforesize	= size;

				WinPE32TreeTableRecord RPC_DISPATCH_FUNCTION_1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> RPC_DISPATCH_FUNCTION_1Item	= new TreeItem<>(RPC_DISPATCH_FUNCTION_1);
//				RPC_DISPATCH_FUNCTION_1Item.setExpanded(true);
				RPC_DISPATCH_FUNCTIONItem.getChildren().add(RPC_DISPATCH_FUNCTION_1Item);
			}
		}
	}

	private void makeMidlStublessProxyInfo(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int transferSyntaxFlag, int dispatchTableCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2		= 0;
		int pStubDescPos	= 0;
		int ProcFormatStringPos	= 0;
		ArrayList<Integer> procedureFormatStringOffsetTable	= null;
		ArrayList<Integer> typeFormatStringOffsetTable = new ArrayList<>();
		typeFormatStringOffsetTable.add(0);
//		typeFormatStringOffsetTable.add(2);
		String tmpStr	= "";
		int midlSyntaxInfoCount	= 0;


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//MIDL_STUBLESS_PROXY_INFO
			name		= "MIDL_STUBLESS_PROXY_INFO";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x30;
			value		= "";
			analysis	= "";
			notes		= MIDL_STUBLESS_PROXY_INFONotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_STUBLESS_PROXY_INFO					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_STUBLESS_PROXY_INFOItem 	= new TreeItem<>(MIDL_STUBLESS_PROXY_INFO);
//			MIDL_STUBLESS_PROXY_INFOItem.setExpanded(true);
			item.getChildren().add(MIDL_STUBLESS_PROXY_INFOItem);


			//0x00	PMIDL_STUB_DESC	pStubDesc
			name	= "pStubDesc";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUBLESS_PROXY_INFO_pStubDescNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pStubDesc				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pStubDescItem	= new TreeItem<>(pStubDesc);
//			pStubDescItem.setExpanded(true);
			MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(pStubDescItem);

			pStubDescPos	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(transferSyntaxFlag==0 || transferSyntaxFlag==2) {	//unknown or NDR64
				if(pStubDescPos>0 && pStubDescPos+0x98<=dataSize) {
					//MIDL_STUB_DESC作成
					makeMidlStubDesc(pStubDescItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pStubDescPos, null, transferSyntaxFlag);
				}
			}


			//0x08	PFORMAT_STRING	ProcFormatString
			name	= "ProcFormatString";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUBLESS_PROXY_INFO_ProcFormatStringNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ProcFormatString					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ProcFormatStringItem	= new TreeItem<>(ProcFormatString);
//			ProcFormatStringItem.setExpanded(true);
			MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(ProcFormatStringItem);

			ProcFormatStringPos	= (int)(vl-imageBaseAddress)-startSectionRVA;


			if(transferSyntaxFlag==0 || transferSyntaxFlag==1) {	//unknown or NDR
				//0x10	const unsigned short *	FormatStringOffset
				name	= "FormatStringOffset";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_STUBLESS_PROXY_INFO_FormatStringOffsetNotes;
				beforesize	= size;

				WinPE32TreeTableRecord FormatStringOffset				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FormatStringOffsetItem	= new TreeItem<>(FormatStringOffset);
//				FormatStringOffsetItem.setExpanded(true);
				MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(FormatStringOffsetItem);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
				if(pos2>0 && pos2<dataSize && transferSyntaxFlag==1) {
					//FmtStringOffsetTable作成
					procedureFormatStringOffsetTable	= makeFmtStringOffsetTable(FormatStringOffsetItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount);
				}

				if(ProcFormatStringPos>0 && ProcFormatStringPos<dataSize && procedureFormatStringOffsetTable!=null && transferSyntaxFlag==1) {
					//MIDL_PROC_FORMAT_STRING作成
					makeMidlProcFormatString(ProcFormatStringItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, ProcFormatStringPos, dispatchTableCount, procedureFormatStringOffsetTable, typeFormatStringOffsetTable, transferSyntaxFlag);
				}

				if(pStubDescPos>0 && pStubDescPos+0x98<=dataSize && transferSyntaxFlag==1) {
					//MIDL_STUB_DESC作成
					makeMidlStubDesc(pStubDescItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pStubDescPos, null, transferSyntaxFlag);
				}
			}else if(transferSyntaxFlag==2) {	//NDR64
				//0x10	ULONGLONG*	FormatInfoRef
				name	= "FormatInfoRef";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_STUBLESS_PROXY_INFO_FormatInfoRefNotes;
				beforesize	= size;

				WinPE32TreeTableRecord FormatInfoRef				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FormatInfoRefItem	= new TreeItem<>(FormatInfoRef);
//				FormatInfoRefItem.setExpanded(true);
				MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(FormatInfoRefItem);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
				if(pos2>0 && pos2<dataSize) {
					//FormatInfoRef作成
					makeFormatInfoRef(FormatInfoRefItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount);
				}
			}


			//0x18	 PRPC_SYNTAX_IDENTIFIER	pTransferSyntax
			name	= "pTransferSyntax";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase() + "\n";
			}
			notes		= MIDL_STUBLESS_PROXY_INFO_pTransferSyntaxNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pTransferSyntax					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pTransferSyntaxItem	= new TreeItem<>(pTransferSyntax);
//			pTransferSyntaxItem.setExpanded(true);
			MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(pTransferSyntaxItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x14<=dataSize) {
				//RPC_SYNTAX_IDENTIFIER作成
				tmpStr	= makeRpcSyntaxIdentifire(pTransferSyntaxItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
				pTransferSyntax.setAnalysis(pTransferSyntax.getAnalysis() + tmpStr);
			}


			//0x20	 ULONG_PTR	nCount
			name	= "nCount";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUBLESS_PROXY_INFO_nCountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord nCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> nCountItem	= new TreeItem<>(nCount);
//			nCountItem.setExpanded(true);
			MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(nCountItem);

			midlSyntaxInfoCount	= (int)vl;


			//0x28	 PMIDL_SYNTAX_INFO	pSyntaxInfo
			name	= "pSyntaxInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUBLESS_PROXY_INFO_pSyntaxInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pSyntaxInfo					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pSyntaxInfoItem	= new TreeItem<>(pSyntaxInfo);
//			pSyntaxInfoItem.setExpanded(true);
			MIDL_STUBLESS_PROXY_INFOItem.getChildren().add(pSyntaxInfoItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x50*midlSyntaxInfoCount<=dataSize && midlSyntaxInfoCount>0) {
				//MIDL_SYNTAX_INFO作成
				makeMidlSyntaxInfo(pSyntaxInfoItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, midlSyntaxInfoCount);
			}
		}
	}

	private void makeMidlServerInfo(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int transferSyntaxFlag, int dispatchTableCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2		= 0;
		int pStubDescPos	= 0;
		int ProcStringPos	= 0;
		ArrayList<Integer> procedureFormatStringOffsetTable	= null;
		ArrayList<Integer> typeFormatStringOffsetTable = new ArrayList<>();
		typeFormatStringOffsetTable.add(0);
//		typeFormatStringOffsetTable.add(2);
		String tmpStr	= "";
		int midlSyntaxInfoCount	= 0;


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//MIDL_SERVER_INFO
			name		= "MIDL_SERVER_INFO";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x40;
			value		= "";
			analysis	= "";
			notes		= MIDL_SERVER_INFONotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_SERVER_INFO					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_SERVER_INFOItem 	= new TreeItem<>(MIDL_SERVER_INFO);
//			MIDL_SERVER_INFOItem.setExpanded(true);
			item.getChildren().add(MIDL_SERVER_INFOItem);


			//0x00	PMIDL_STUB_DESC	pStubDesc
			name	= "pStubDesc";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_SERVER_INFO_pStubDescNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pStubDesc				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pStubDescItem	= new TreeItem<>(pStubDesc);
//			pStubDescItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(pStubDescItem);

			pStubDescPos	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(transferSyntaxFlag==0 || transferSyntaxFlag==2) {	//unknown or NDR64
				if(pStubDescPos>0 && pStubDescPos+0x98<=dataSize) {
					//MIDL_STUB_DESC作成
					makeMidlStubDesc(pStubDescItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pStubDescPos, null, transferSyntaxFlag);
				}
			}


			//0x08	const SERVER_ROUTINE *	DispatchTable
			name	= "DispatchTable";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_SERVER_INFO_DispatchTableNotes;
			beforesize	= size;

			WinPE32TreeTableRecord DispatchTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DispatchTableItem	= new TreeItem<>(DispatchTable);
//			DispatchTableItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(DispatchTableItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+ULONGLONG*dispatchTableCount<=dataSize) {
				//SERVER_ROUTINE作成
				makeServerRoutine(DispatchTableItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount);
			}


			//0x10	PFORMAT_STRING	ProcString
			name	= "ProcString";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_SERVER_INFO_ProcStringNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ProcString				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ProcStringItem	= new TreeItem<>(ProcString);
//			ProcStringItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(ProcStringItem);

			ProcStringPos	= (int)(vl-imageBaseAddress)-startSectionRVA;


			if(transferSyntaxFlag==0 || transferSyntaxFlag==1) {	//unknown or NDR
				//0x18	const unsigned short *	FmtStringOffset
				name	= "FmtStringOffset";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SERVER_INFO_FmtStringOffsetNotes;
				beforesize	= size;

				WinPE32TreeTableRecord FmtStringOffset					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FmtStringOffsetItem	= new TreeItem<>(FmtStringOffset);
//				FmtStringOffsetItem.setExpanded(true);
				MIDL_SERVER_INFOItem.getChildren().add(FmtStringOffsetItem);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
				if(pos2>0 && pos2<dataSize && transferSyntaxFlag==1) {
					//FmtStringOffsetTable作成
					procedureFormatStringOffsetTable	= makeFmtStringOffsetTable(FmtStringOffsetItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount);
				}

				if(ProcStringPos>0 && ProcStringPos<dataSize && procedureFormatStringOffsetTable!=null && transferSyntaxFlag==1) {
					//MIDL_PROC_FORMAT_STRING作成
					makeMidlProcFormatString(ProcStringItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, ProcStringPos, dispatchTableCount, procedureFormatStringOffsetTable, typeFormatStringOffsetTable, transferSyntaxFlag);
				}

				if(pStubDescPos>0 && pStubDescPos+0x98<=dataSize && transferSyntaxFlag==1) {
					//MIDL_STUB_DESC作成
					makeMidlStubDesc(pStubDescItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pStubDescPos, typeFormatStringOffsetTable, transferSyntaxFlag);
				}
			}else if(transferSyntaxFlag==2) {	//NDR64
				//0x18	ULONGLONG*	FormatInfoRef
				name	= "FormatInfoRef";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SERVER_INFO_FormatInfoRefNotes;
				beforesize	= size;

				WinPE32TreeTableRecord FormatInfoRef					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FormatInfoRefItem	= new TreeItem<>(FormatInfoRef);
//				FormatInfoRefItem.setExpanded(true);
				MIDL_SERVER_INFOItem.getChildren().add(FormatInfoRefItem);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
				if(pos2>0 && pos2<dataSize) {
					//FormatInfoRef作成
					makeFormatInfoRef(FormatInfoRefItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount);
				}
			}


			//0x20	 const STUB_THUNK *	ThunkTable
			name	= "ThunkTable";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_SERVER_INFO_ThunkTableNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ThunkTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ThunkTableItem	= new TreeItem<>(ThunkTable);
//			ThunkTableItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(ThunkTableItem);


			//0x28	 PRPC_SYNTAX_IDENTIFIER	pTransferSyntax
			name	= "pTransferSyntax";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase() + "\n";
			}
			notes		= MIDL_SERVER_INFO_pTransferSyntaxNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pTransferSyntax					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pTransferSyntaxItem	= new TreeItem<>(pTransferSyntax);
//			pTransferSyntaxItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(pTransferSyntaxItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x14<=dataSize) {
				//RPC_SYNTAX_IDENTIFIER作成
				tmpStr	= makeRpcSyntaxIdentifire(pTransferSyntaxItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
				pTransferSyntax.setAnalysis(pTransferSyntax.getAnalysis() + tmpStr);
			}


			//0x30	 ULONG_PTR	nCount
			name	= "nCount";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_SERVER_INFO_nCountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord nCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> nCountItem	= new TreeItem<>(nCount);
//			nCountItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(nCountItem);

			midlSyntaxInfoCount	= (int)vl;


			//0x38	 PMIDL_SYNTAX_INFO	pSyntaxInfo
			name	= "pSyntaxInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_SERVER_INFO_pSyntaxInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pSyntaxInfo					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pSyntaxInfoItem	= new TreeItem<>(pSyntaxInfo);
//			pSyntaxInfoItem.setExpanded(true);
			MIDL_SERVER_INFOItem.getChildren().add(pSyntaxInfoItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x50*midlSyntaxInfoCount<=dataSize && midlSyntaxInfoCount>0) {
				//MIDL_SYNTAX_INFO作成
				makeMidlSyntaxInfo(pSyntaxInfoItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, midlSyntaxInfoCount);
			}
		}
	}

	private void makeMidlStubDesc(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, ArrayList<Integer> typeFormatStringOffsetTable, int transferSyntaxFlag) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2				= 0;

		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//MIDL_STUB_DESC
			name		= "MIDL_STUB_DESC";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x40;
			value		= "";
			analysis	= "";
			notes		= MIDL_STUB_DESCNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_STUB_DESC					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_STUB_DESCItem 	= new TreeItem<>(MIDL_STUB_DESC);
//			MIDL_STUB_DESCItem.setExpanded(true);
			item.getChildren().add(MIDL_STUB_DESCItem);


			//0x00	void *	RpcInterfaceInformation
			name	= "RpcInterfaceInformation";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_RpcInterfaceInformationNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RpcInterfaceInformation					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RpcInterfaceInformationItem	= new TreeItem<>(RpcInterfaceInformation);
//			RpcInterfaceInformationItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(RpcInterfaceInformationItem);


			//0x08	void *	pfnAllocate
			name	= "pfnAllocate";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_pfnAllocateNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pfnAllocate					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pfnAllocateItem	= new TreeItem<>(pfnAllocate);
//			pfnAllocateItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(pfnAllocateItem);


			//0x10	void *	pfnFree
			name	= "pfnFree";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_pfnFreeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pfnFree					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pfnFreeItem	= new TreeItem<>(pfnFree);
//			pfnFreeItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(pfnFreeItem);


			//0x18	handle_t *	pAutoHandle, handle_t *	pPrimitiveHandle, PGENERIC_BINDING_INFO	pGenericBindingInfo
			name	= "pAutoHandle_pPrimitiveHandle_pGenericBindingInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_pAutoHandle_pPrimitiveHandle_pGenericBindingInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pAutoHandle_pPrimitiveHandle_pGenericBindingInfo					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pAutoHandle_pPrimitiveHandle_pGenericBindingInfoItem	= new TreeItem<>(pAutoHandle_pPrimitiveHandle_pGenericBindingInfo);
//			pAutoHandle_pPrimitiveHandle_pGenericBindingInfoItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(pAutoHandle_pPrimitiveHandle_pGenericBindingInfoItem);


			//0x20	const NDR_RUNDOWN *	apfnNdrRundownRoutines
			name	= "apfnNdrRundownRoutines";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_apfnNdrRundownRoutinesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord apfnNdrRundownRoutines					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> apfnNdrRundownRoutinesItem	= new TreeItem<>(apfnNdrRundownRoutines);
//			apfnNdrRundownRoutinesItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(apfnNdrRundownRoutinesItem);


			//0x28	const GENERIC_BINDING_ROUTINE_PAIR *	aGenericBindingRoutinePairs
			name	= "aGenericBindingRoutinePairs";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_aGenericBindingRoutinePairsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord aGenericBindingRoutinePairs					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> aGenericBindingRoutinePairsItem	= new TreeItem<>(aGenericBindingRoutinePairs);
//			aGenericBindingRoutinePairsItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(aGenericBindingRoutinePairsItem);


			//0x30	const EXPR_EVAL *	apfnExprEval
			name	= "apfnExprEval";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_apfnExprEvalNotes;
			beforesize	= size;

			WinPE32TreeTableRecord apfnExprEval					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> apfnExprEvalItem	= new TreeItem<>(apfnExprEval);
//			apfnExprEvalItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(apfnExprEvalItem);


			//0x38	const XMIT_ROUTINE_QUINTUPLE *	aXmitQuintuple
			name	= "aXmitQuintuple";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_aXmitQuintupleNotes;
			beforesize	= size;

			WinPE32TreeTableRecord aXmitQuintuple					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> aXmitQuintupleItem	= new TreeItem<>(aXmitQuintuple);
//			aXmitQuintupleItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(aXmitQuintupleItem);


			//0x40	const  unsigned char *	pFormatTypes
			name	= "pFormatTypes";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_pFormatTypesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pFormatTypes					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pFormatTypesItem	= new TreeItem<>(pFormatTypes);
//			pFormatTypesItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(pFormatTypesItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2<dataSize && transferSyntaxFlag==1 && typeFormatStringOffsetTable!=null) {
				//MIDL_TYPE_FORMAT_STRING作成
				makeMidlTypeFormatString(pFormatTypesItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, typeFormatStringOffsetTable, transferSyntaxFlag);
			}


			//0x48	int	fCheckBounds
			name	= "fCheckBounds";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			if(v==1) {
				analysis	+= "bounds_check on";
			}else {
				analysis	+= "bounds_check off";
			}
			notes		= MIDL_STUB_DESC_fCheckBoundsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord fCheckBounds					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> fCheckBoundsItem	= new TreeItem<>(fCheckBounds);
//			fCheckBoundsItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(fCheckBoundsItem);


			//0x4c	unsigned long	Version
			name	= "Version";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	+= "NDRVersion="+getStringToInt(String.format("%02X", data[offset+1]).toUpperCase()+String.format("%02X", data[offset]).toUpperCase(), false)+"."+getStringToInt(String.format("%02X", data[offset+3]).toUpperCase()+String.format("%02X", data[offset+2]).toUpperCase(), false);
			notes		= MIDL_STUB_DESC_VersionNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Version					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> VersionItem	= new TreeItem<>(Version);
//			VersionItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(VersionItem);


			//0x50	MALLOC_FREE_STRUCT *	pMallocFreeStruct
			name	= "pMallocFreeStruct";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_pMallocFreeStructNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pMallocFreeStruct					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pMallocFreeStructItem	= new TreeItem<>(pMallocFreeStruct);
//			pMallocFreeStructItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(pMallocFreeStructItem);


			//0x58	long	MIDLVersion
			name	= "MIDLVersion";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= LONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	= "MIDLVersion="+data[offset+3]+"."+data[offset+2]+"."+getStringToInt(String.format("%02X", data[offset+1]).toUpperCase()+String.format("%02X", data[offset]).toUpperCase(), false);
			notes		= MIDL_STUB_DESC_MIDLVersionNotes;
			beforesize	= size;

			WinPE32TreeTableRecord MIDLVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDLVersionItem	= new TreeItem<>(MIDLVersion);
//			MIDLVersionItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(MIDLVersionItem);


			//0x5c	int	Padding
			name	= "Padding";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= MIDL_STUB_DESC_PaddingNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PaddingItem	= new TreeItem<>(Padding);
//			PaddingItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(PaddingItem);


			//0x60	const COMM_FAULT_OFFSETS *	CommFaultOffsets
			name	= "CommFaultOffsets";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_CommFaultOffsetsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord CommFaultOffsets					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> CommFaultOffsetsItem	= new TreeItem<>(CommFaultOffsets);
//			CommFaultOffsetsItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(CommFaultOffsetsItem);


			//0x68	const USER_MARSHAL_ROUTINE_QUADRUPLE *	aUserMarshalQuadruple
			name	= "aUserMarshalQuadruple";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_aUserMarshalQuadrupleNotes;
			beforesize	= size;

			WinPE32TreeTableRecord aUserMarshalQuadruple				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> aUserMarshalQuadrupleItem	= new TreeItem<>(aUserMarshalQuadruple);
//			aUserMarshalQuadrupleItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(aUserMarshalQuadrupleItem);


			//0x70	const NDR_NOTIFY_ROUTINE *	NotifyRoutineTable
			name	= "NotifyRoutineTable";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_NotifyRoutineTableNotes;
			beforesize	= size;

			WinPE32TreeTableRecord NotifyRoutineTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NotifyRoutineTableItem	= new TreeItem<>(NotifyRoutineTable);
//			NotifyRoutineTableItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(NotifyRoutineTableItem);


			//0x78	ULONGLONG	mFlags
			name	= "mFlags";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			if((vl&0x00000001)!=0) {
				analysis	+= "RPC_INTERFACE_HAS_PIPES(0x00000001)\n";
			}
			if((vl&0x02000000)!=0) {
				analysis	+= "RPCFLG_HAS_MULTI_SYNTAXES(0x02000000)\n";
			}
			if((vl&0x04000000)!=0) {
				analysis	+= "RPCFLG_HAS_CALLBACK(0x04000000)\n";
			}
			notes		= MIDL_STUB_DESC_mFlagsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord mFlags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> mFlagsItem	= new TreeItem<>(mFlags);
//			mFlagsItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(mFlagsItem);


			//0x80	const NDR_CS_ROUTINES *	CsRoutineTables
			name	= "CsRoutineTables";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_CsRoutineTablesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord CsRoutineTables				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> CsRoutineTablesItem	= new TreeItem<>(CsRoutineTables);
//			CsRoutineTablesItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(CsRoutineTablesItem);


			//0x88	void *	ProxyServerInfo
			name	= "ProxyServerInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_ProxyServerInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ProxyServerInfo					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ProxyServerInfoItem	= new TreeItem<>(ProxyServerInfo);
//			ProxyServerInfoItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(ProxyServerInfoItem);


			//0x90	const NDR_EXPR_DESC *	pExprInfo
			name	= "pExprInfo";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= MIDL_STUB_DESC_pExprInfoNotes;
			beforesize	= size;

			WinPE32TreeTableRecord pExprInfo				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> pExprInfoItem	= new TreeItem<>(pExprInfo);
//			pExprInfoItem.setExpanded(true);
			MIDL_STUB_DESCItem.getChildren().add(pExprInfoItem);
		}
	}

	private void makeServerRoutine(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int dispatchTableCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//SERVER_ROUTINE
			name		= "SERVER_ROUTINE";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= ULONGLONG;
			value		= "";
			analysis	= "";
			notes		= SERVER_ROUTINENotes;
			beforesize	= 0;

			WinPE32TreeTableRecord SERVER_ROUTINE				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> SERVER_ROUTINEItem 	= new TreeItem<>(SERVER_ROUTINE);
//			SERVER_ROUTINEItem.setExpanded(true);
			item.getChildren().add(SERVER_ROUTINEItem);

			for(int j=0; j<dispatchTableCount; j++) {
				//0xXX	__RPC_API * SERVER_ROUTINE
				name	= "SERVER_ROUTINE["+j+"]";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= SERVER_ROUTINENotes;
				beforesize	= size;

				WinPE32TreeTableRecord SERVER_ROUTINE_1					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> SERVER_ROUTINE_1Item	= new TreeItem<>(SERVER_ROUTINE_1);
//				SERVER_ROUTINE_1Item.setExpanded(true);
				SERVER_ROUTINEItem.getChildren().add(SERVER_ROUTINE_1Item);
			}
		}
	}

	private void makeMidlProcFormatString(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int dispatchTableCount, ArrayList<Integer> procedureFormatStringOffsetTable, ArrayList<Integer> typeFormatStringOffsetTable, int transferSyntaxFlag) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int ret			= 0;
		int sizeCount	= 0;
		ArrayList<Integer> procOffsetTable	= new ArrayList<>(new TreeSet<>(procedureFormatStringOffsetTable));

		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			//MIDL_PROC_FORMAT_STRING
			name		= "MIDL_PROC_FORMAT_STRING";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0;
			value		= "";
			analysis	= "";
			notes		= MIDL_PROC_FORMAT_STRINGNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_PROC_FORMAT_STRING				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_PROC_FORMAT_STRINGItem 	= new TreeItem<>(MIDL_PROC_FORMAT_STRING);
//			MIDL_PROC_FORMAT_STRINGItem.setExpanded(true);
			item.getChildren().add(MIDL_PROC_FORMAT_STRINGItem);


			for(int j=0; j<dispatchTableCount; j++) {
				//0xXX	variable MIDL_PROC_FORMAT_STRING
				name	= "MIDL_PROC_FORMAT_STRING["+j+"]";
				rawAddr	= startSectionRawAddr + pos + procOffsetTable.get(j);
				raw		= rawAddr;
				rva		= startSectionRVA + pos + procOffsetTable.get(j);
				offset	= pos + procOffsetTable.get(j);
				if(j<dispatchTableCount-1) {
					size	= procOffsetTable.get(j+1) - procOffsetTable.get(j);
				}else {
					size	= BYTE;
				}
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				notes		= MIDL_PROC_FORMAT_STRINGNotes;
				beforesize	= 0;

				WinPE32TreeTableRecord MIDL_PROC_FORMAT_STRING_1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> MIDL_PROC_FORMAT_STRING_1Item	= new TreeItem<>(MIDL_PROC_FORMAT_STRING_1);
//				MIDL_PROC_FORMAT_STRING_1Item.setExpanded(true);
				MIDL_PROC_FORMAT_STRINGItem.getChildren().add(MIDL_PROC_FORMAT_STRING_1Item);


				//0xXX	unsigned char Format[PROC_FORMAT_STRING_SIZE]
				name	= "ProcFormat["+ procOffsetTable.get(j) +"]";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				if(j<dispatchTableCount-1) {
					size	= procOffsetTable.get(j+1) - procOffsetTable.get(j);
				}else {
					size	= BYTE;
				}
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				analysis	+= "format_string_offset="+procOffsetTable.get(j)+"\n";
				notes		= MIDL_PROC_FORMAT_STRING_FormatNotes;

				WinPE32TreeTableRecord Format				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FormatItem	= new TreeItem<>(Format);
//				FormatItem.setExpanded(true);
				MIDL_PROC_FORMAT_STRING_1Item.getChildren().add(FormatItem);

				MIDL_PROC_FORMAT_STRING_1.setName(MIDL_PROC_FORMAT_STRING_1.getName()+":"+name);

				//ProcedureFormatStringを分析する
				ret	= analyzeProcedureFormatString(Format, data, dataSize, offset, typeFormatStringOffsetTable, transferSyntaxFlag);

				if(size==BYTE) {
					//size更新
					Format.setSize(String.format("%08X", ret).toUpperCase());
					MIDL_PROC_FORMAT_STRING_1.setSize(String.format("%08X", ret).toUpperCase());
					sizeCount	+= ret;

					//value更新
					value	= "";
					for(int i=offset+ret-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					Format.setValue(value);
					MIDL_PROC_FORMAT_STRING_1.setValue(value);
				}else {
					sizeCount	+= size;
				}
			}

			//size更新
			MIDL_PROC_FORMAT_STRING.setSize(String.format("%08X", sizeCount).toUpperCase());
		}
	}

	private int analyzeProcedureFormatString(WinPE32TreeTableRecord Format, byte[]data, int dataSize, int pos, ArrayList<Integer> typeFormatStringOffsetTable, int transferSyntaxFlag) {

		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;

		byte handle_type	= 0;
		byte Oi_flags		= 0;
		int	rpc_flags		= 0;
		int proc_num		= 0;
		int stack_size		= 0;
		byte explicit_handle_type	= 0;
		byte flags			= 0;
		byte context_rundown_routine_index	= 0;
		byte param_num		= 0;
		byte flag			= 0;
		byte size			= 0;
		int offset			= 0;
		byte binding_routine_pair_index	= 0;
		int constant_client_buffer_size	= 0;
		int constant_server_buffer_size	= 0;
		byte INTERPRETER_OPT_FLAGS	= 0;
		int number_of_params	= 0;
		int extension_version	= 0;
		byte INTERPRETER_OPT_FLAGS2	= 0;
		int ClientCorrHint	= 0;
		int ServerCorrHint	= 0;
		int NotifyIndex	= 0;
		int FloatDoubleMask	= 0;
		int PARAM_ATTRIBUTES	= 0;
		int stack_offset	= 0;
		byte type_format_char	= 0;
		int type_offset	= 0;

		int startPos	= pos;


		if(magicNumber.equals("010B")) {	//PE32

		}else if(magicNumber.equals("020B")){	//PE32+
			if(transferSyntaxFlag==1) {	// NDR
				/*
				 * Reference:
				 * https://learn.microsoft.com/en-us/windows/win32/rpc/rpc-ndr-format-strings
				 */
				//-Oif Header
				analysis	+= "========== -Oif Header ==========\n";

				//handle_type<1>
				value	= "";
				value	+= String.format("%02X", data[pos]).toUpperCase();
				handle_type	= data[pos];
				analysis	+= "handle_type<1>:" + value;
				if(handle_type==0x31) {	//FC_BIND_GENERIC
					analysis	+= " =>FC_BIND_GENERIC(0x31)\n";
				}else if(handle_type==0x32) {	//FC_BIND_PRIMITIVE
					analysis	+= " =>FC_BIND_PRIMITIVE(0x32)\n";
				}else if(handle_type==0x33) {	//FC_AUTO_HANDLE
					analysis	+= " =>FC_AUTO_HANDLE(0x33)\n";
				}else if(handle_type==0x34) {	//FC_CALLBACK_HANDLE
					analysis	+= " =>FC_CALLBACK_HANDLE(0x34)\n";
				}else if(handle_type==0x0) {	//explicit handle
					analysis	+= " =>explicit handle(0x0)\n";
				}else {
					analysis	+= " =>unknown\n";

					Format.setAnalysis(Format.getAnalysis()+analysis);

					return 1;
				}

				pos	+= 1;


				//Oi_flags<1>
				value	= "";
				value	+= String.format("%02X", data[pos]).toUpperCase();
				Oi_flags	= data[pos];
				analysis	+= "Oi_flags<1>:" + value;
				if(Oi_flags!=0 && Oi_flags!=0x80) {
					analysis	+=	" =>";
				}
				if((Oi_flags&0x1)!=0) {	//Oi_FULL_PTR_USED
					analysis	+= "Oi_FULL_PTR_USED(0x1), ";
				}
				if((Oi_flags&0x2)!=0) {	//Oi_RPCSS_ALLOC_USED
					analysis	+= "Oi_RPCSS_ALLOC_USED(0x2), ";
				}
				if((Oi_flags&0x4)!=0) {	//Oi_OBJECT_PROC
					analysis	+= "Oi_OBJECT_PROC(0x4), ";
				}
				if((Oi_flags&0x8)!=0) {	//Oi_HAS_RPCFLAGS
					analysis	+= "Oi_HAS_RPCFLAGS(0x8), ";
				}
				if((Oi_flags&0x10)!=0) {	//ENCODE_IS_USED
					analysis	+= "ENCODE_IS_USED(0x10), ";
				}
				if((Oi_flags&0x20)!=0) {	//DECODE_IS_USED, Oi_HAS_COMM_OR_FAULT(In raw RPC only), Oi_OBJ_USE_V2_INTERPRETER(In DCOM only)
					analysis	+= "DECODE_IS_USED(0x20), Oi_HAS_COMM_OR_FAULT(In raw RPC only), Oi_OBJ_USE_V2_INTERPRETER(In DCOM only), ";
				}
				if((Oi_flags&0x40)!=0) {	//Oi_USE_NEW_INIT_ROUTINES
					analysis	+= "Oi_USE_NEW_INIT_ROUTINES(0x40), ";
				}
				analysis	+= "\n";

				pos	+= 1;


				//[rpc_flags<4>]
				value	= "";
				for(int i=pos+4-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				rpc_flags	= getStringToInt(value, false);
				analysis	+= "rpc_flags<4>:" + value + "\n";

				pos	+= 4;


				//proc_num<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				proc_num	= getStringToInt(value, false);
				analysis	+= "proc_num<2>:" + value;
				analysis	+= " =>" + proc_num + "\n";

				pos	+= 2;


				//stack_size<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				stack_size	= getStringToInt(value, false);
				analysis	+= "stack_size<2>:" + value;
				analysis	+= " =>" + stack_size + " bytes\n";

				pos	+= 2;


				//[explicit_handle_description<>]
				if(handle_type==0x0) {
					//explicit_handle_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					explicit_handle_type	= data[pos];
					analysis	+= "explicit_handle_type<1>:" + value;
					if(explicit_handle_type==0x30) {	//FC_BIND_CONTEXT
						analysis	+= " =>FC_BIND_CONTEXT(0x30)\n";
					}else if(explicit_handle_type==0x31) {	//FC_BIND_GENERIC
						analysis	+= " =>FC_BIND_GENERIC(0x31)\n";
					}else if(explicit_handle_type==0x32) {	//FC_BIND_PRIMITIVE
						analysis	+= " =>FC_BIND_PRIMITIVE(0x32)\n";
					}else {
						analysis	+= " =>unknown\n";

						Format.setAnalysis(Format.getAnalysis()+analysis);

						return pos+1-startPos;
					}

					pos	+= 1;


					if(explicit_handle_type==0x30) {	//FC_BIND_CONTEXT
						//flags<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						flags	= data[pos];
						analysis	+= "flags<1>:" + value;
						if(flags!=0 && flags!=0x10) {
							analysis	+= " =>";
						}
						if((flags&0x1)!=0) {	//NDR_CONTEXT_HANDLE_CANNOT_BE_NULL
							analysis	+= "NDR_CONTEXT_HANDLE_CANNOT_BE_NULL(0x1)";
						}
						if((flags&0x2)!=0) {	//NDR_CONTEXT_HANDLE_SERIALIZE
							analysis	+= "NDR_CONTEXT_HANDLE_SERIALIZE(0x2)";
						}
						if((flags&0x4)!=0) {	//NDR_CONTEXT_HANDLE_NO_SERIALIZE
							analysis	+= "NDR_CONTEXT_HANDLE_NO_SERIALIZE(0x4)";
						}
						if((flags&0x8)!=0) {	//NDR_STRICT_CONTEXT_HANDLE
							analysis	+= "NDR_STRICT_CONTEXT_HANDLE(0x8)";
						}
						if((flags&0x20)!=0) {	//HANDLE_PARAM_IS_OUT
							analysis	+= "HANDLE_PARAM_IS_OUT(0x20)";
						}
						if((flags&0x21)!=0) {	//HANDLE_PARAM_IS_RETURN
							analysis	+= "HANDLE_PARAM_IS_RETURN(0x21)";
						}
						if((flags&0x40)!=0) {	//HANDLE_PARAM_IS_IN
							analysis	+= "HANDLE_PARAM_IS_IN(0x40)";
						}
						if((flags&0x80)!=0) {	//HANDLE_PARAM_IS_VIA_PTR
							analysis	+= "HANDLE_PARAM_IS_VIA_PTR(0x80)";
						}
						analysis	+= "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//context_rundown_routine_index<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						context_rundown_routine_index	= data[pos];
						analysis	+= "context_rundown_routine_index<1>:" + value;
						analysis	+= " =>" + context_rundown_routine_index + "\n";

						pos	+= 1;


						//param_num<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						param_num	= data[pos];
						analysis	+= "param_num<1>:" + value;
						analysis	+= " =>" + param_num + "\n";

						pos	+= 1;
					}else if(explicit_handle_type==0x31) {	//FC_BIND_GENERIC
						//flag_and_size<1>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						flag	= data[pos];
						size	= data[pos+1];
						analysis	+= "flag_and_size<1>:" + value;
						analysis	+= " =>flag=" + flag + ", size=" + size + " bytes\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//binding_routine_pair_index<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						binding_routine_pair_index	= data[pos];
						analysis	+= "binding_routine_pair_index<1>:" + value;
						analysis	+= " =>" + binding_routine_pair_index + "\n";

						pos	+= 1;


						//FC_PAD<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD<1>:" + value + "\n";

						pos	+= 1;
					}else if(explicit_handle_type==0x32) {	//FC_BIND_PRIMITIVE
						//flag<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						flag	= data[pos];
						analysis	+= "flag<1>:" + value;
						analysis	+= " =>" + flag + "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;
					}
				}


				//constant_client_buffer_size<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				constant_client_buffer_size	= getStringToInt(value, false);
				analysis	+= "constant_client_buffer_size<2>:" + value;
				analysis	+= " =>" + constant_client_buffer_size + " bytes\n";

				pos	+= 2;


				//constant_server_buffer_size<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				constant_server_buffer_size	= getStringToInt(value, false);
				analysis	+= "constant_server_buffer_size<2>:" + value;
				analysis	+= " =>" + constant_server_buffer_size + " bytes\n";

				pos	+= 2;


				//INTERPRETER_OPT_FLAGS<1>
				value	= "";
				value	+= String.format("%02X", data[pos]).toUpperCase();
				INTERPRETER_OPT_FLAGS	= data[pos];
				analysis	+= "INTERPRETER_OPT_FLAGS<1>:" + value;
				if(INTERPRETER_OPT_FLAGS!=0) {
					analysis	+= " =>";
				}
				if((INTERPRETER_OPT_FLAGS&0x1)!=0) {	//ServerMustSize
					analysis	+= "ServerMustSize(0x1), ";
				}
				if((INTERPRETER_OPT_FLAGS&0x2)!=0) {	//ClientMustSize
					analysis	+= "ClientMustSize(0x2), ";
				}
				if((INTERPRETER_OPT_FLAGS&0x4)!=0) {	//HasReturn
					analysis	+= "HasReturn(0x4), ";
				}
				if((INTERPRETER_OPT_FLAGS&0x8)!=0) {	//HasPipes
					analysis	+= "HasPipes(0x8), ";
				}
				if((INTERPRETER_OPT_FLAGS&0x20)!=0) {	//HasAsyncUuid
					analysis	+= "HasAsyncUuid(0x20), ";
				}
				if((INTERPRETER_OPT_FLAGS&0x40)!=0) {	//HasExtensions
					analysis	+= "HasExtensions(0x40), ";
				}
				if((INTERPRETER_OPT_FLAGS&0x80)!=0) {	//HasAsyncHandle
					analysis	+= "HasAsyncHandle(0x80), ";
				}
				analysis	+= "\n";

				pos	+= 1;


				//number_of_params<1>
				value	= "";
				value	+= String.format("%02X", data[pos]).toUpperCase();
				number_of_params	= (int)(data[pos]&0xff);
				analysis	+= "number_of_params<1>:" + value;
				analysis	+= " =>" + number_of_params + "\n";

				pos	+= 1;


				//extension_version<1>
				value	= "";
				value	+= String.format("%02X", data[pos]).toUpperCase();
				extension_version	= (int)(data[pos]&0xff);
				analysis	+= "extension_version<1>:" + value;
				analysis	+= " =>" + extension_version + " bytes\n";

				pos	+= 1;


				//INTERPRETER_OPT_FLAGS2<1>
				value	= "";
				value	+= String.format("%02X", data[pos]).toUpperCase();
				INTERPRETER_OPT_FLAGS2	= data[pos];
				analysis	+= "INTERPRETER_OPT_FLAGS2<1>:" + value;
				if(INTERPRETER_OPT_FLAGS2!=0 && INTERPRETER_OPT_FLAGS2!=0x20 && INTERPRETER_OPT_FLAGS2!=0x40 && INTERPRETER_OPT_FLAGS2!=0x80) {
					analysis	+= " =>";
				}
				if((INTERPRETER_OPT_FLAGS2&0x1)!=0) {	//HasNewCorrDesc
					analysis	+= "HasNewCorrDesc(0x1), ";
				}
				if((INTERPRETER_OPT_FLAGS2&0x2)!=0) {	//ClientCorrCheck
					analysis	+= "ClientCorrCheck(0x2), ";
				}
				if((INTERPRETER_OPT_FLAGS2&0x4)!=0) {	//ServerCorrCheck
					analysis	+= "ServerCorrCheck(0x4), ";
				}
				if((INTERPRETER_OPT_FLAGS2&0x8)!=0) {	//HasNotify
					analysis	+= "HasNotify(0x8), ";
				}
				if((INTERPRETER_OPT_FLAGS2&0x10)!=0) {	//HasNotify2
					analysis	+= "HasNotify2(0x10), ";
				}
				analysis	+= "\n";

				pos	+= 1;


				//ClientCorrHint<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				ClientCorrHint	= getStringToInt(value, false);
				analysis	+= "ClientCorrHint<2>:" + value;
				if(ClientCorrHint==0) {
					analysis	+= " =>default size\n";
				}else {
					analysis	+= " =>" + ClientCorrHint + " bytes\n";
				}

				pos	+= 2;


				//ServerCorrHint<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				ServerCorrHint	= getStringToInt(value, false);
				analysis	+= "ServerCorrHint<2>:" + value;
				if(ServerCorrHint==0) {
					analysis	+= " =>default size\n";
				}else {
					analysis	+= " =>"+ServerCorrHint+" bytes\n";
				}

				pos	+= 2;


				//NotifyIndex<2>
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				NotifyIndex	= getStringToInt(value, false);
				analysis	+= "NotifyIndex<2>:" + value;
				analysis	+= " =>" + NotifyIndex + "\n";

				pos	+= 2;


				//[ FloatDoubleMask<2> ]
				value	= "";
				for(int i=pos+2-1; i>=pos; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				FloatDoubleMask	= getStringToInt(value, false);
				analysis	+= "FloatDoubleMask<2>:" + value;
				if((FloatDoubleMask&0x1)!=0) {
					analysis	+= " =>A float value should be loaded to the register.";
				}
				if((FloatDoubleMask&0x10)!=0) {
					analysis	+= " =>A double value should be loaded to the register.";
				}
				analysis	+= "\n";

				pos	+= 2;


				for(int j=0; j<number_of_params; j++) {
					//-Oif Parameter
					if(number_of_params>0) {
						analysis	+= "========== -Oif Parameter[" + j + "]==========\n";
					}

					//PARAM_ATTRIBUTES<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					PARAM_ATTRIBUTES	= getStringToInt(value, false);
					analysis	+= "PARAM_ATTRIBUTES<2>:" + value;
					analysis	+= " =>";
					if((PARAM_ATTRIBUTES&0x1)!=0) {	//MustSize
						analysis	+= "MustSize(0x1), ";
					}
					if((PARAM_ATTRIBUTES&0x2)!=0) {	//MustFree
						analysis	+= "MustFree(0x2), ";
					}
					if((PARAM_ATTRIBUTES&0x4)!=0) {	//IsPipe
						analysis	+= "IsPipe(0x4), ";
					}
					if((PARAM_ATTRIBUTES&0x8)!=0) {	//IsIn
						analysis	+= "IsIn(0x8), ";
					}
					if((PARAM_ATTRIBUTES&0x10)!=0) {	//IsOut
						analysis	+= "IsOut(0x10), ";
					}
					if((PARAM_ATTRIBUTES&0x20)!=0) {	//IsReturn
						analysis	+= "IsReturn(0x20), ";
					}
					if((PARAM_ATTRIBUTES&0x40)!=0) {	//IsBasetype
						analysis	+= "IsBasetype(0x40), ";
					}
					if((PARAM_ATTRIBUTES&0x80)!=0) {	//IsByValue
						analysis	+= "IsByValue(0x80), ";
					}
					if((PARAM_ATTRIBUTES&0x100)!=0) {	//IsSimpleRef
						analysis	+= "IsSimpleRef(0x100), ";
					}
					if((PARAM_ATTRIBUTES&0x200)!=0) {	//IsDontCallFreeInst
						analysis	+= "IsDontCallFreeInst(0x200), ";
					}
					if((PARAM_ATTRIBUTES&0x400)!=0) {	//SaveForAsyncFinish
						analysis	+= "SaveForAsyncFinish(0x400), ";
					}
					if((PARAM_ATTRIBUTES&0xe000)!=0) {	//ServerAllocSize
						analysis	+= "ServerAllocSize(0xe000), ";
					}
					analysis	+= "\n";

					pos	+= 2;


					//stack_offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					stack_offset	= getStringToInt(value, false);
					analysis	+= "stack_offset<2>:" + value;
					analysis	+= " =>" + stack_offset + "\n";

					pos	+= 2;


					if((PARAM_ATTRIBUTES&0x40)!=0) {	//IsBasetype
						//type_format_char<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						type_format_char	= data[pos];
						analysis	+= "type_format_char<1>:" + value;
						if(type_format_char==0x1) {	//FC_BYTE
							analysis	+= " =>FC_BYTE(0x1)\n";
						}else if(type_format_char==0x2) {	//FC_CHAR
							analysis	+= " =>FC_CHAR(0x2)\n";
						}else if(type_format_char==0x3) {	//FC_SMALL
							analysis	+= " =>FC_SMALL(0x3)\n";
						}else if(type_format_char==0x4) {	//FC_USMALL
							analysis	+= " =>FC_USMALL(0x4)\n";
						}else if(type_format_char==0x5) {	//FC_WCHAR
							analysis	+= " =>FC_WCHAR(0x5)\n";
						}else if(type_format_char==0x6) {	//FC_SHORT
							analysis	+= " =>FC_SHORT(0x6)\n";
						}else if(type_format_char==0x7) {	//FC_USHORT
							analysis	+= " =>FC_USHORT(0x7)\n";
						}else if(type_format_char==0x8) {	//FC_LONG
							analysis	+= " =>FC_LONG(0x8)\n";
						}else if(type_format_char==0x9) {	//FC_ULONG
							analysis	+= " =>FC_ULONG(0x9)\n";
						}else if(type_format_char==0xa) {	//FC_FLOAT
							analysis	+= " =>FC_FLOAT(0xa)\n";
						}else if(type_format_char==0xb) {	//FC_HYPER
							analysis	+= " =>FC_HYPER(0xb)\n";
						}else if(type_format_char==0xc) {	//FC_DOUBLE
							analysis	+= " =>FC_DOUBLE(0xc)\n";
						}else if(type_format_char==0xd) {	//FC_ENUM16
							analysis	+= " =>FC_ENUM16(0xd)\n";
						}else if(type_format_char==0xe) {	//FC_ENUM32
							analysis	+= " =>FC_ENUM32(0xe)\n";
						}else if(type_format_char==0x10) {	//FC_ERROR_STATUS_T
							analysis	+= " =>FC_ERROR_STATUS_T(0x10)\n";
						}else if(type_format_char==0xb8) {	//FC_INT3264
							analysis	+= " =>FC_INT3264(0xb8)\n";
						}else if(type_format_char==0xb9) {	//FC_UINT3264
							analysis	+= " =>FC_UINT3264(0xb9)\n";
						}else {
							analysis	+= " =>unknown type\n";
						}

						pos	+= 1;


						//unused<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "unused<1>:" + value + "\n";

						pos	+= 1;
					}else {
						//type_offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						type_offset	= getStringToInt(value, false);
						typeFormatStringOffsetTable.add(type_offset);
						analysis	+= "type_offset<2>:" + value;
						analysis	+= " =>" + type_offset + " =>TypeFormat["+ type_offset + "]\n";

						pos	+= 2;
					}
				}
			}
		}

		Format.setAnalysis(Format.getAnalysis()+analysis);

		return pos-startPos;
	}

	private ArrayList<Integer> makeFmtStringOffsetTable(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int dispatchTableCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		ArrayList<Integer> fmtStringOffsetTable = new ArrayList<>();

		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			//FmtStringOffsetTable
			name		= "FmtStringOffsetTable";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= USHORT*dispatchTableCount;
			value		= "";
			analysis	= "";
			notes		= FmtStringOffsetTableNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord FmtStringOffsetTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FmtStringOffsetTableItem 	= new TreeItem<>(FmtStringOffsetTable);
//			FmtStringOffsetTableItem.setExpanded(true);
			item.getChildren().add(FmtStringOffsetTableItem);

			for(int j=0; j<dispatchTableCount; j++) {
				//0xXX	unsigned short FmtStringOffsetTable
				name	= "FmtStringOffsetTable["+j+"]";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= USHORT;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				v			= getStringToInt(value, false);
				fmtStringOffsetTable.add(v);
				analysis	= "";
				analysis	+= v;
				notes		= FmtStringOffsetTableNotes;
				beforesize	= size;

				WinPE32TreeTableRecord FmtStringOffsetTable_1					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FmtStringOffsetTable_1Item	= new TreeItem<>(FmtStringOffsetTable_1);
//				FmtStringOffsetTable_1Item.setExpanded(true);
				FmtStringOffsetTableItem.getChildren().add(FmtStringOffsetTable_1Item);
			}
		}

		return fmtStringOffsetTable;
	}

	private void makeMidlTypeFormatString(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, ArrayList<Integer> typeFormatStringOffsetTable, int transferSyntaxFlag) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";


		//保存用
		ArrayList<Integer> typeOffsetTableBase	= new ArrayList<>(new TreeSet<>(typeFormatStringOffsetTable));
		ArrayList<Integer> typeOffsetTableSearch	= null;
		ArrayList<Integer> typeOffsetTable	= null;
		int typeOffsetTableBaseCount		= typeOffsetTableBase.size();
		int typeOffsetTableSearchCount		= 0;
		int typeOffsetTableCount			= 0;
		int basePos		= pos;
		int ret			= 0;
		int sizeCount	= 0;

		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			//TypeFormatStringのオフセットを取得する
			for(int i=0; i<typeOffsetTableBaseCount; i++) {
				typeOffsetTableSearch	= new ArrayList<>();

				ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+typeOffsetTableBase.get(i), transferSyntaxFlag, typeOffsetTableSearch);

				typeOffsetTableSearchCount	= typeOffsetTableSearch.size();
				for(int j=0; j<typeOffsetTableSearchCount; j++) {
					typeFormatStringOffsetTable.add(typeOffsetTableSearch.get(j));
				}
			}

			typeOffsetTable	= new ArrayList<>(new TreeSet<>(typeFormatStringOffsetTable));
			typeOffsetTableCount	= typeOffsetTable.size();
			Collections.sort(typeFormatStringOffsetTable);


			//MIDL_TYPE_FORMAT_STRING
			name		= "MIDL_TYPE_FORMAT_STRING";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0;
			value		= "";
			analysis	= "";
			notes		= MIDL_TYPE_FORMAT_STRINGNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_TYPE_FORMAT_STRING				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_TYPE_FORMAT_STRINGItem 	= new TreeItem<>(MIDL_TYPE_FORMAT_STRING);
//			MIDL_TYPE_FORMAT_STRINGItem.setExpanded(true);
			item.getChildren().add(MIDL_TYPE_FORMAT_STRINGItem);


			for(int j=0; j<typeOffsetTableCount; j++) {
				//0xXX	variable MIDL_TYPE_FORMAT_STRING
				name	= "MIDL_TYPE_FORMAT_STRING["+j+"]";
				rawAddr	= startSectionRawAddr + basePos + typeOffsetTable.get(j);
				raw		= rawAddr;
				rva		= startSectionRVA + basePos + typeOffsetTable.get(j);
				offset	= basePos + typeOffsetTable.get(j);
				if(j<typeOffsetTableCount-1) {
					size	= typeOffsetTable.get(j+1) - typeOffsetTable.get(j);
				}else {
					size	= BYTE;
				}
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				notes		= MIDL_TYPE_FORMAT_STRINGNotes;
				beforesize	= 0;

				WinPE32TreeTableRecord MIDL_TYPE_FORMAT_STRING_1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> MIDL_TYPE_FORMAT_STRING_1Item	= new TreeItem<>(MIDL_TYPE_FORMAT_STRING_1);
//				MIDL_TYPE_FORMAT_STRING_1Item.setExpanded(true);
				MIDL_TYPE_FORMAT_STRINGItem.getChildren().add(MIDL_TYPE_FORMAT_STRING_1Item);


				//0xXX	unsigned char Format[TYPE_FORMAT_STRING_SIZE]
				name	= "TypeFormat["+ typeOffsetTable.get(j) +"]";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				if(j<typeOffsetTableCount-1) {
					size	= typeOffsetTable.get(j+1) - typeOffsetTable.get(j);
				}else {
					size	= BYTE;
				}
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				analysis	+= "format_string_offset="+typeOffsetTable.get(j)+"\n";
				notes		= MIDL_TYPE_FORMAT_STRING_FormatNotes;

				WinPE32TreeTableRecord Format				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FormatItem	= new TreeItem<>(Format);
//				FormatItem.setExpanded(true);
				MIDL_TYPE_FORMAT_STRING_1Item.getChildren().add(FormatItem);

				MIDL_TYPE_FORMAT_STRING_1.setName(MIDL_TYPE_FORMAT_STRING_1.getName()+":"+name);

				//TypeFormatStringを分析する
				ret	= analyzeTypeFormatString(Format, data, dataSize, basePos, offset, transferSyntaxFlag, null);

				//size更新
				Format.setSize(String.format("%08X", ret).toUpperCase());
				MIDL_TYPE_FORMAT_STRING_1.setSize(String.format("%08X", ret).toUpperCase());
				sizeCount	+= ret;

				//value更新
				value	= "";
				for(int i=offset+ret-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				Format.setValue(value);
				MIDL_TYPE_FORMAT_STRING_1.setValue(value);
			}

			//size更新
//			MIDL_TYPE_FORMAT_STRING.setSize(String.format("%08X", sizeCount).toUpperCase());
		}
	}

	private String matchNdrType(byte type) {
		String result	= "";

		if(type==0x0) {	//FC_ZERO
			result	+= "FC_ZERO(0x0)";
		}else if(type==0x1) {	//FC_BYTE
			result	+= "FC_BYTE(0x1)";
		}else if(type==0x2) {	//FC_CHAR
			result	+= "FC_CHAR(0x2)";
		}else if(type==0x3) {	//FC_SMALL
			result	+= "FC_SMALL(0x3)";
		}else if(type==0x4) {	//FC_USMALL
			result	+= "FC_USMALL(0x4)";
		}else if(type==0x5) {	//FC_WCHAR
			result	+= "FC_WCHAR(0x5)";
		}else if(type==0x6) {	//FC_SHORT
			result	+= "FC_SHORT(0x6)";
		}else if(type==0x7) {	//FC_USHORT
			result	+= "FC_USHORT(0x7)";
		}else if(type==0x8) {	//FC_LONG
			result	+= "FC_LONG(0x8)";
		}else if(type==0x9) {	//FC_ULONG
			result	+= "FC_ULONG(0x9)";
		}else if(type==0xa) {	//FC_FLOAT
			result	+= "FC_FLOAT(0xa)";
		}else if(type==0xb) {	//FC_HYPER
			result	+= "FC_HYPER(0xb)";
		}else if(type==0xc) {	//FC_DOUBLE
			result	+= "FC_DOUBLE(0xc)";
		}else if(type==0xd) {	//FC_ENUM16
			result	+= "FC_ENUM16(0xd)";
		}else if(type==0xe) {	//FC_ENUM32
			result	+= "FC_ENUM32(0xe)";
		}else if(type==0x10) {	//FC_ERROR_STATUS_T
			result	+= "FC_ERROR_STATUS_T(0x10)";
		}else if(type==0x11) {	//FC_RP
			result	+= "FC_RP(0x11)";
		}else if(type==0x12) {	//FC_UP
			result	+= "FC_UP(0x12)";
		}else if(type==0x13) {	//FC_OP
			result	+= "FC_OP(0x13)";
		}else if(type==0x14) {	//FC_FP
			result	+= "FC_FP(0x14)";
		}else if(type==0x15) {	//FC_STRUCT
			result	+= "FC_STRUCT(0x15)";
		}else if(type==0x16) {	//FC_PSTRUCT
			result	+= "FC_PSTRUCT(0x16)";
		}else if(type==0x17) {	//FC_CSTRUCT
			result	+= "FC_CSTRUCT(0x17)";
		}else if(type==0x18) {	//FC_CPSTRUCT
			result	+= "FC_CPSTRUCT(0x18)";
		}else if(type==0x19) {	//FC_CVSTRUCT
			result	+= "FC_CVSTRUCT(0x19)";
		}else if(type==0x1a) {	//FC_BOGUS_STRUCT
			result	+= "FC_BOGUS_STRUCT(0x1a)";
		}else if(type==0x1b) {	//FC_CARRAY
			result	+= "FC_CARRAY(0x1b)";
		}else if(type==0x1c) {	//FC_CVARRAY
			result	+= "FC_CVARRAY(0x1c)";
		}else if(type==0x1d) {	//FC_SMFARRAY
			result	+= "FC_SMFARRAY(0x1d)";
		}else if(type==0x1e) {	//FC_LGFARRAY
			result	+= "FC_LGFARRAY(0x1e)";
		}else if(type==0x1f) {	//FC_SMVARRAY
			result	+= "FC_SMVARRAY(0x1f)";
		}else if(type==0x20) {	//FC_LGVARRAY
			result	+= "FC_LGVARRAY(0x20)";
		}else if(type==0x21) {	//FC_BOGUS_ARRAY
			result	+= "FC_BOGUS_ARRAY(0x21)";
		}else if(type==0x22) {	//FC_C_CSTRING
			result	+= "FC_C_CSTRING(0x22)";
		}else if(type==0x23) {	//FC_C_BSTRING
			result	+= "FC_C_BSTRING(0x23)";
		}else if(type==0x24) {	//FC_C_SSTRING
			result	+= "FC_C_SSTRING(0x24)";
		}else if(type==0x25) {	//FC_C_WSTRING
			result	+= "FC_C_WSTRING(0x25)";
		}else if(type==0x26) {	//FC_CSTRING
			result	+= "FC_CSTRING(0x26)";
		}else if(type==0x27) {	//FC_BSTRING
			result	+= "FC_BSTRING(0x27)";
		}else if(type==0x28) {	//FC_SSTRING
			result	+= "FC_SSTRING(0x28)";
		}else if(type==0x29) {	//FC_WSTRING
			result	+= "FC_WSTRING(0x29)";
		}else if(type==0x2a) {	//FC_ENCAPSULATED_UNION
			result	+= "FC_ENCAPSULATED_UNION(0x2a)";
		}else if(type==0x2b) {	//FC_NON_ENCAPSULATED_UNION
			result	+= "FC_NON_ENCAPSULATED_UNION(0x2b)";
		}else if(type==0x2c) {	//FC_BYTE_COUNT_POINTER
			result	+= "FC_BYTE_COUNT_POINTER(0x2c)";
		}else if(type==0x2d) {	//FC_TRANSMIT_AS
			result	+= "FC_TRANSMIT_AS(0x2d)";
		}else if(type==0x2e) {	//FC_REPRESENT_AS
			result	+= "FC_REPRESENT_AS(0x2e)";
		}else if(type==0x2f) {	//FC_IP
			result	+= "FC_IP(0x2f)";
		}else if(type==0x30) {	//FC_BIND_CONTEXT
			result	+= "FC_BIND_CONTEXT(0x30)";
		}else if(type==0x31) {	//FC_BIND_GENERIC
			result	+= "FC_BIND_GENERIC(0x31)";
		}else if(type==0x32) {	//FC_BIND_PRIMITIVE
			result	+= "FC_BIND_PRIMITIVE(0x32)";
		}else if(type==0x33) {	//FC_AUTO_HANDLE
			result	+= "FC_AUTO_HANDLE(0x33)";
		}else if(type==0x34) {	//FC_CALLBACK_HANDLE
			result	+= "FC_CALLBACK_HANDLE(0x34)";
		}else if(type==0x35) {	//FC_UNUSED1
			result	+= "FC_UNUSED1(0x35)";
		}else if(type==0x36) {	//FC_POINTER
			result	+= "FC_POINTER(0x36)";
		}else if(type==0x37) {	//FC_ALIGNM2
			result	+= "FC_ALIGNM2(0x37)";
		}else if(type==0x38) {	//FC_ALIGNM4
			result	+= "FC_ALIGNM4(0x38)";
		}else if(type==0x39) {	//FC_ALIGNM8
			result	+= "FC_ALIGNM8(0x39)";
		}else if(type==0x3a) {	//FC_UNUSED2
			result	+= "FC_UNUSED2(0x3a)";
		}else if(type==0x3b) {	//FC_UNUSED3
			result	+= "FC_UNUSED3(0x3b)";
		}else if(type==0x3c) {	//FC_UNUSED4
			result	+= "FC_UNUSED4(0x3c)";
		}else if(type==0x3d) {	//FC_STRUCTPAD1
			result	+= "FC_STRUCTPAD1(0x3d)";
		}else if(type==0x3e) {	//FC_STRUCTPAD2
			result	+= "FC_STRUCTPAD2(0x3e)";
		}else if(type==0x3f) {	//FC_STRUCTPAD3
			result	+= "FC_STRUCTPAD3(0x3f)";
		}else if(type==0x40) {	//FC_STRUCTPAD4
			result	+= "FC_STRUCTPAD4(0x40)";
		}else if(type==0x41) {	//FC_STRUCTPAD5
			result	+= "FC_STRUCTPAD5(0x41)";
		}else if(type==0x42) {	//FC_STRUCTPAD6
			result	+= "FC_STRUCTPAD6(0x42)";
		}else if(type==0x43) {	//FC_STRUCTPAD7
			result	+= "FC_STRUCTPAD7(0x43)";
		}else if(type==0x44) {	//FC_STRING_SIZED
			result	+= "FC_STRING_SIZED(0x44)";
		}else if(type==0x45) {	//FC_UNUSED5
			result	+= "FC_UNUSED5(0x45)";
		}else if(type==0x46) {	//FC_NO_REPEAT
			result	+= "FC_NO_REPEAT(0x46)";
		}else if(type==0x47) {	//FC_FIXED_REPEAT
			result	+= "FC_FIXED_REPEAT(0x47)";
		}else if(type==0x48) {	//FC_VARIABLE_REPEAT
			result	+= "FC_VARIABLE_REPEAT(0x48)";
		}else if(type==0x49) {	//FC_FIXED_OFFSET
			result	+= "FC_FIXED_OFFSET(0x49)";
		}else if(type==0x4a) {	//FC_VARIABLE_OFFSET
			result	+= "FC_VARIABLE_OFFSET(0x4a)";
		}else if(type==0x4b) {	//FC_PP
			result	+= "FC_PP(0x4b)";
		}else if(type==0x4c) {	//FC_EMBEDDED_COMPLEX
			result	+= "FC_EMBEDDED_COMPLEX(0x4c)";
		}else if(type==0x4d) {	//FC_IN_PARAM
			result	+= "FC_IN_PARAM(0x4d)";
		}else if(type==0x4e) {	//FC_IN_PARAM_BASETYPE
			result	+= "FC_IN_PARAM_BASETYPE(0x4e)";
		}else if(type==0x4f) {	//FC_IN_PARAM_NO_FREE_INST
			result	+= "FC_IN_PARAM_NO_FREE_INST(0x4f)";
		}else if(type==0x50) {	//FC_IN_OUT_PARAM
			result	+= "FC_IN_OUT_PARAM(0x50)";
		}else if(type==0x51) {	//FC_OUT_PARAM
			result	+= "FC_OUT_PARAM(0x51)";
		}else if(type==0x52) {	//FC_RETURN_PARAM
			result	+= "FC_RETURN_PARAM(0x52)";
		}else if(type==0x53) {	//FC_RETURN_PARAM_BASETYPE
			result	+= "FC_RETURN_PARAM_BASETYPE(0x53)";
		}else if(type==0x54) {	//FC_DEREFERENCE
			result	+= "FC_DEREFERENCE(0x54)";
		}else if(type==0x55) {	//FC_DIV_2
			result	+= "FC_DIV_2(0x55)";
		}else if(type==0x56) {	//FC_MULT_2
			result	+= "FC_MULT_2(0x56)";
		}else if(type==0x57) {	//FC_ADD_1
			result	+= "FC_ADD_1(0x57)";
		}else if(type==0x58) {	//FC_SUB_1
			result	+= "FC_SUB_1(0x58)";
		}else if(type==0x59) {	//FC_CALLBACK
			result	+= "FC_CALLBACK(0x59)";
		}else if(type==0x5a) {	//FC_CONSTANT_IID
			result	+= "FC_CONSTANT_IID(0x5a)";
		}else if(type==0x5b) {	//FC_END
			result	+= "FC_END(0x5b)";
		}else if(type==0x5c) {	//FC_PAD
			result	+= "FC_PAD(0x5c)";
		}else if(type==0x5d) {	//FC_EXPR
			result	+= "FC_EXPR(0x5d)";
		}else if(type==0x74) {	//FC_SPLIT_DEREFERENCE
			result	+= "FC_SPLIT_DEREFERENCE(0x74)";
		}else if(type==0x75) {	//FC_SPLIT_DIV_2
			result	+= "FC_SPLIT_DIV_2(0x75)";
		}else if(type==0x76) {	//FC_SPLIT_MULT_2
			result	+= "FC_SPLIT_MULT_2(0x76)";
		}else if(type==0x77) {	//FC_SPLIT_ADD_1
			result	+= "FC_SPLIT_ADD_1(0x77)";
		}else if(type==0x78) {	//FC_SPLIT_SUB_1
			result	+= "FC_SPLIT_SUB_1(0x78)";
		}else if(type==0x79) {	//FC_SPLIT_CALLBACK
			result	+= "FC_SPLIT_CALLBACK(0x79)";
		}else if(type==0xb1) {	//FC_HARD_STRUCT
			result	+= "FC_HARD_STRUCT(0xb1)";
		}else if(type==0xb2) {	//FC_TRANSMIT_AS_PTR
			result	+= "FC_TRANSMIT_AS_PTR(0xb2)";
		}else if(type==0xb3) {	//FC_REPRESENT_AS_PTR
			result	+= "FC_REPRESENT_AS_PTR(0xb3)";
		}else if(type==0xb4) {	//FC_USER_MARSHAL
			result	+= "FC_USER_MARSHAL(0xb4)";
		}else if(type==0xb5) {	//FC_PIPE
			result	+= "FC_PIPE(0xb5)";
		}else if(type==0xb6) {	//FC_BLKHOLE
			result	+= "FC_BLKHOLE(0xb6)";
		}else if(type==0xb7) {	//FC_RANGE
			result	+= "FC_RANGE(0xb7)";
		}else if(type==0xb8) {	//FC_INT3264
			result	+= "FC_INT3264(0xb8)";
		}else if(type==0xb9) {	//FC_UINT3264
			result	+= "FC_UINT3264(0xb9)";
		}else if(type==0xba) {	//FC_END_OF_UNIVERSE
			result	+= "FC_END_OF_UNIVERSE(0xba)";
		}else {
			result	+= "unknown type";
		}

		return result;
	}

	private String matchCorrelationType(byte type) {
		String result	= "";

		if(type==0x0) {	//FC_NORMAL_CONFORMANCE
			result	+= "FC_NORMAL_CONFORMANCE(0x00)";
		}else if(type==0x10) {	//FC_POINTER_CONFORMANCE
			result	+= "FC_POINTER_CONFORMANCE(0x10)";
		}else if(type==0x20) {	//FC_TOP_LEVEL_CONFORMANCE
			result	+= "FC_TOP_LEVEL_CONFORMANCE(0x20)";
		}else if(type==0x40) {	//FC_CONSTANT_CONFORMANCE
			result	+= "FC_CONSTANT_CONFORMANCE(0x40)";
		}else if(type==0x80) {	//FC_TOP_LEVEL_MULTID_CONFORMANCE
			result	+= "FC_TOP_LEVEL_MULTID_CONFORMANCE(0x80)";
		}else {
			result	+= "unknown type";
		}

		return result;
	}


	private String matchNdr64Type(byte type) {
		String result	= "";

		if(type==0x0) {	//FC64_ZERO
			result	+= "FC64_ZERO(0x0)";
		}else if(type==0x1) {	//FC64_UINT8
			result	+= "FC64_UINT8(0x1)";
		}else if(type==0x2) {	//FC64_INT8
			result	+= "FC64_INT8(0x2)";
		}else if(type==0x3) {	//FC64_UINT16
			result	+= "FC64_UINT16(0x3)";
		}else if(type==0x4) {	//FC64_INT16
			result	+= "FC64_INT16(0x4)";
		}else if(type==0x5) {	//FC64_INT32
			result	+= "FC64_INT32(0x5)";
		}else if(type==0x6) {	//FC64_UINT32
			result	+= "FC64_UINT32(0x6)";
		}else if(type==0x7) {	//FC64_INT64
			result	+= "FC64_INT64(0x7)";
		}else if(type==0x8) {	//FC64_UINT64
			result	+= "FC64_UINT64(0x8)";
		}else if(type==0x9) {	//FC64_INT128
			result	+= "FC64_INT128(0x9)";
		}else if(type==0xa) {	//FC64_UINT128
			result	+= "FC64_UINT128(0xa)";
		}else if(type==0xb) {	//FC64_FLOAT32
			result	+= "FC64_FLOAT32(0xb)";
		}else if(type==0xc) {	//FC64_FLOAT64
			result	+= "FC64_FLOAT64(0xc)";
		}else if(type==0xd) {	//FC64_FLOAT80
			result	+= "FC64_FLOAT80(0xd)";
		}else if(type==0xe) {	//FC64_FLOAT128
			result	+= "FC64_FLOAT128(0xe)";
		}else if(type==0x10) {	//FC64_CHAR
			result	+= "FC64_CHAR(0x10)";
		}else if(type==0x11) {	//FC64_WCHAR
			result	+= "FC64_WCHAR(0x11)";
		}else if(type==0x12) {	//FC64_IGNORE
			result	+= "FC64_IGNORE(0x12)";
		}else if(type==0x13) {	//FC64_ERROR_STATUS_T
			result	+= "FC64_ERROR_STATUS_T(0x13)";
		}else if(type==0x14) {	//FC64_POINTER
			result	+= "FC64_POINTER(0x14)";
		}else if(type==0x20) {	//FC64_RP
			result	+= "FC64_RP(0x20)";
		}else if(type==0x21) {	//FC64_UP
			result	+= "FC64_UP(0x21)";
		}else if(type==0x22) {	//FC64_OP
			result	+= "FC64_OP(0x22)";
		}else if(type==0x23) {	//FC64_FP
			result	+= "FC64_FP(0x23)";
		}else if(type==0x24) {	//FC64_IP
			result	+= "FC64_IP(0x24)";
		}else if(type==0x30) {	//FC64_STRUCT
			result	+= "FC64_STRUCT(0x30)";
		}else if(type==0x31) {	//FC64_PSTRUCT
			result	+= "FC64_PSTRUCT(0x31)";
		}else if(type==0x32) {	//FC64_CONF_STRUCT
			result	+= "FC64_CONF_STRUCT(0x32)";
		}else if(type==0x33) {	//FC64_CONF_PSTRUCT
			result	+= "FC64_CONF_PSTRUCT(0x33)";
		}else if(type==0x34) {	//FC64_BOGUS_STRUCT
			result	+= "FC64_BOGUS_STRUCT(0x34)";
		}else if(type==0x35) {	//FC64_FORCED_BOGUS_STRUCT
			result	+= "FC64_FORCED_BOGUS_STRUCT(0x35)";
		}else if(type==0x36) {	//FC64_CONF_BOGUS_STRUCT
			result	+= "FC64_CONF_BOGUS_STRUCT(0x36)";
		}else if(type==0x37) {	//FC64_FORCED_CONF_BOGUS_STRUCT
			result	+= "FC64_FORCED_CONF_BOGUS_STRUCT(0x37)";
		}else if(type==0x3c) {	//FC64_SYSTEM_HANDLE
			result	+= "FC64_SYSTEM_HANDLE(0x3c)";
		}else if(type==0x40) {	//FC64_FIX_ARRAY
			result	+= "FC64_FIX_ARRAY(0x40)";
		}else if(type==0x41) {	//FC64_CONF_ARRAY
			result	+= "FC64_CONF_ARRAY(0x41)";
		}else if(type==0x42) {	//FC64_VAR_ARRAY
			result	+= "FC64_VAR_ARRAY(0x42)";
		}else if(type==0x43) {	//FC64_CONFVAR_ARRAY
			result	+= "FC64_CONFVAR_ARRAY(0x43)";
		}else if(type==0x44) {	//FC64_FIX_FORCED_BOGUS_ARRAY
			result	+= "FC64_FIX_FORCED_BOGUS_ARRAY(0x44)";
		}else if(type==0x45) {	//FC64_FIX_BOGUS_ARRAY
			result	+= "FC64_FIX_BOGUS_ARRAY(0x45)";
		}else if(type==0x46) {	//FC64_FORCED_BOGUS_ARRAY
			result	+= "FC64_FORCED_BOGUS_ARRAY(0x46)";
		}else if(type==0x47) {	//FC64_BOGUS_ARRAY
			result	+= "FC64_BOGUS_ARRAY(0x47)";
		}else if(type==0x50) {	//FC64_ENCAPSULATED_UNION
			result	+= "FC64_ENCAPSULATED_UNION(0x50)";
		}else if(type==0x51) {	//FC64_NON_ENCAPSULATED_UNION
			result	+= "FC64_NON_ENCAPSULATED_UNION(0x51)";
		}else if(type==0x60) {	//FC64_CHAR_STRING
			result	+= "FC64_CHAR_STRING(0x60)";
		}else if(type==0x61) {	//FC64_WCHAR_STRING
			result	+= "FC64_WCHAR_STRING(0x61)";
		}else if(type==0x62) {	//FC64_STRUCT_STRING
			result	+= "FC64_STRUCT_STRING(0x62)";
		}else if(type==0x63) {	//FC64_CONF_CHAR_STRING
			result	+= "FC64_CONF_CHAR_STRING(0x63)";
		}else if(type==0x64) {	//FC64_CONF_WCHAR_STRING
			result	+= "FC64_CONF_WCHAR_STRING(0x64)";
		}else if(type==0x65) {	//FC64_CONF_STRUCT_STRING
			result	+= "FC64_CONF_STRUCT_STRING(0x65)";
		}else if(type==0x70) {	//FC64_BIND_CONTEXT
			result	+= "FC64_BIND_CONTEXT(0x70)";
		}else if(type==0x71) {	//FC64_BIND_GENERIC
			result	+= "FC64_BIND_GENERIC(0x71)";
		}else if(type==0x72) {	//FC64_BIND_PRIMITIVE
			result	+= "FC64_BIND_PRIMITIVE(0x72)";
		}else if(type==0x73) {	//FC64_AUTO_HANDLE
			result	+= "FC64_AUTO_HANDLE(0x73)";
		}else if(type==0x74) {	//FC64_CALLBACK_HANDLE
			result	+= "FC64_CALLBACK_HANDLE(0x74)";
		}else if(type==0x75) {	//FC64_SUPPLEMENT
			result	+= "FC64_SUPPLEMENT(0x75)";
		}else if(type==0x80) {	//FC64_NO_REPEAT
			result	+= "FC64_NO_REPEAT(0x80)";
		}else if(type==0x81) {	//FC64_FIXED_REPEAT
			result	+= "FC64_FIXED_REPEAT(0x81)";
		}else if(type==0x82) {	//FC64_VARIABLE_REPEAT
			result	+= "FC64_VARIABLE_REPEAT(0x82)";
		}else if(type==0x83) {	//FC64_FIXED_OFFSET
			result	+= "FC64_FIXED_OFFSET(0x83)";
		}else if(type==0x84) {	//FC64_VARIABLE_OFFSET
			result	+= "FC64_VARIABLE_OFFSET(0x84)";
		}else if(type==0x90) {	//FC64_STRUCTPADN
			result	+= "FC64_STRUCTPADN(0x90)";
		}else if(type==0x91) {	//FC64_EMBEDDED_COMPLEX
			result	+= "FC64_EMBEDDED_COMPLEX(0x91)";
		}else if(type==0x92) {	//FC64_BUFFER_ALIGN
			result	+= "FC64_BUFFER_ALIGN(0x92)";
		}else if(type==0x93) {	//FC64_END
			result	+= "FC64_END(0x93)";
		}else if(type==0xa0) {	//FC64_TRANSMIT_AS
			result	+= "FC64_TRANSMIT_AS(0xa0)";
		}else if(type==0xa1) {	//FC64_REPRESENT_AS
			result	+= "FC64_REPRESENT_AS(0xa1)";
		}else if(type==0xa2) {	//FC64_USER_MARSHAL
			result	+= "FC64_USER_MARSHAL(0xa2)";
		}else if(type==0xa3) {	//FC64_PIPE
			result	+= "FC64_PIPE(0xa3)";
		}else if(type==0xa4) {	//FC64_RANGE
			result	+= "FC64_RANGE(0xa4)";
		}else if(type==0xa5) {	//FC64_PAD
			result	+= "FC64_PAD(0xa5)";
		}else {
			result	+= "unknown type";
		}

		return result;
	}

	private int analyzeTypeFormatString(WinPE32TreeTableRecord Format, byte[]data, int dataSize, int basePos, int pos, int transferSyntaxFlag, ArrayList<Integer> offsetTable) {

		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;

		byte pointer_type		= 0;
		byte pointer_attributes	= 0;
		byte simple_type		= 0;
		int offset_to_complex_description	= 0;
		byte type	= 0;
		byte array_type	= 0;
		int alignment	= 0;
		int total_size	= 0;
		int element_size	= 0;
		int number_elements	= 0;
		int pointer_instance_layout_count	= 0;
		byte element_description	= 0;
		int element_description_count	= 0;
		int offset_to_pointer_in_memory	= 0;
		int offset_to_pointer_in_buffer	= 0;
		int iterations	= 0;
		int increment	= 0;
		int offset_to_array	= 0;
		int number_of_pointers	= 0;
		byte string_type	= 0;
		int string_size	= 0;
		byte correlation_type	= 0;
		byte upper_4_bits	= 0;
		byte lower_4_bits	= 0;
		byte correlation_operator	= 0;
		int offset	= 0;
		int robust_flags	= 0;
		byte structure_type	= 0;
		int memory_size	= 0;
		int offset_to_array_description	= 0;
		byte member_layout	= 0;
		int member_layout_index	= 0;
		byte layout	= 0;
		int layout_index	= 0;
		int offset_to_description	= 0;
		int enum_offset	= 0;
		int copy_size	= 0;
		int mem_copy_incr	= 0;
		int union_description_offset	= 0;
		int offset_to_conformant_array_description	= 0;
		int offset_to_pointer_layout	= 0;
		byte union_type	= 0;
		byte switch_type	= 0;
		int union_arms	= 0;
		int union_alignment	= 0;
		int arm_counter	= 0;
		int arm_case_value	= 0;
		int offset_to_arm_description	= 0;
		int default_arm_description	= 0;
		int offset_to_size_and_arm_description	= 0;
		byte transmit_as_and_represent_as_type	= 0;
		byte flags	= 0;
		int quintuple_index	= 0;
		int presented_type_memory_size	= 0;
		int transmitted_type_buffer_size	= 0;
		int transmitted_type_offset	= 0;
		byte user_marshal_type	= 0;
		int quadruple_index	= 0;
		int user_type_memory_size	= 0;
		int offset_to_the_transmitted_type	= 0;
		byte range_type	= 0;
		byte flags_type	= 0;
		int low_value	= 0;
		int high_value	= 0;

		String tmpStr	= "";
		int startPos	= pos;
		int off			= 0;
		int ret			= 0;


		if(magicNumber.equals("010B")) {	//PE32

		}else if(magicNumber.equals("020B")){	//PE32+
			if(transferSyntaxFlag==1) {	// NDR
				/*
				 * Reference:
				 * https://learn.microsoft.com/en-us/windows/win32/rpc/type-format-strings
				 */
				if(data[pos]==0x0) {
					//NdrFCShort<2>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "NdrFCShort<2>:" + value + "\n";

					pos	+= 2;
				}else if(data[pos]==0x11 || data[pos]==0x12 || data[pos]==0x13 || data[pos]==0x14) {	//Common Pointers
					//pointer_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					pointer_type	= data[pos];
					analysis	+= "pointer_type<1>:" + value;
					if(pointer_type==0x11) {	//FC_RP
						analysis	+= " =>FC_RP(0x11)\n";
					}else if(pointer_type==0x12) {	//FC_UP
						analysis	+= " =>FC_UP(0x12)\n";
					}else if(pointer_type==0x13) {	//FC_OP
						analysis	+= " =>FC_OP(0x13)\n";
					}else if(pointer_type==0x14) {	//FC_FP
						analysis	+= " =>FC_FP(0x14)\n";
					}

					pos	+= 1;


					//pointer_attributes<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					pointer_attributes	= data[pos];
					analysis	+= "pointer_attributes<1>:" + value;
					analysis	+= " =>";
					if((pointer_attributes&0x1)!=0) {
						analysis	+= "FC_ALLOCATE_ALL_NODES(0x1), ";
					}
					if((pointer_attributes&0x2)!=0) {
						analysis	+= "FC_DONT_FREE(0x2), ";
					}
					if((pointer_attributes&0x4)!=0) {
						analysis	+= "FC_ALLOCED_ON_STACK(0x4), ";
					}
					if((pointer_attributes&0x8)!=0) {
						analysis	+= "FC_SIMPLE_POINTER(0x8), ";
					}
					if((pointer_attributes&0x10)!=0) {
						analysis	+= "FC_POINTER_DEREF(0x10), ";
					}
					analysis	+= "\n";

					pos	+= 1;


					if((pointer_attributes&0x8)!=0) {
						//simple_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						simple_type	= data[pos];
						analysis	+= "simple_type<1>:" + value;
						analysis	+= " =>" + matchNdrType(simple_type) + "\n";

						pos	+= 1;


						//FC_PAD
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD:" + value + "\n";

						pos	+= 1;
					}else {
						//offset_to_complex_description<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset_to_complex_description	= getStringToInt(value, false);
						analysis	+= "offset_to_complex_description<2>:" + value;
						off			= pos + offset_to_complex_description - basePos;
						analysis	+= " =>" + offset_to_complex_description + " =>TypeFormat[" + off + "]\n";

						if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
							offsetTable.add(off);
							ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
						}

						pos	+= 2;
					}
				}else if(data[pos]==0x2f) {	//Interface Pointers
					//pointer_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					pointer_type	= data[pos];
					analysis	+= "pointer_type<1>:" + value;
					analysis	+= " =>FC_IP(0x2f)\n";

					pos	+= 1;


					//FC_CONSTANT_IID<1> or FC_PAD
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					type	= data[pos];
					analysis	+= "FC_CONSTANT_IID or FC_PAD:" + value + "\n";

					pos	+= 1;


					if(type==0x5c) {	// FC_PAD(0x5c)
						//iid_description<>
						//correlation_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_type	= data[pos];
						analysis	+= "correlation_type<1>:" + value;
						upper_4_bits	= (byte)(correlation_type & 0xf0);
						lower_4_bits	= (byte)(correlation_type & 0x0f);
						analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

						pos	+= 1;


						//correlation_operator<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_operator	= data[pos];
						analysis	+= "correlation_operator<1>:" + value;
						analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//[robust_flags<2>]
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						robust_flags	= getStringToInt(value, false);
						analysis	+= "robust_flags<2>:" + value;
						analysis	+= " =>";
						if((robust_flags&0x1)!=0) {	//Early(0x1)
							analysis	+= "Early(0x1), ";
						}else if((robust_flags&0x2)!=0) {	//Split(0x2)
							analysis	+= "Split(0x2), ";
						}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
							analysis	+= "IsIidIs(0x4), ";
						}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
							analysis	+= "DontCheck(0x8), ";
						}
						analysis	+= "\n";

						pos	+= 2;
					}else {	//FC_CONSTANT_IID(0x5a)
						//iid<16>
						value	= "";
						for(int i=pos+16-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	+= "iid<16>:" + value;
						tmpStr	= getBytesToGuidString(data, pos);
						analysis	+= " =>" + tmpStr + "\n";

						pos	+= 16;
					}
				}else if(data[pos]==0x4c) {	//Byte Count Pointers
					//pointer_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					pointer_type	= data[pos];
					analysis	+= "pointer_type<1>:" + value;
					analysis	+= " =>FC_BYTE_COUNT_POINTER(0x4c)\n";

					pos	+= 1;


					if(data[pos]==0x5c) {	//FC_PAD
						//FC_PAD
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD:" + value + "\n";

						pos	+= 1;


						//byte_count_description<>
						//correlation_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_type	= data[pos];
						analysis	+= "correlation_type<1>:" + value;
						upper_4_bits	= (byte)(correlation_type & 0xf0);
						lower_4_bits	= (byte)(correlation_type & 0x0f);
						analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

						pos	+= 1;


						//correlation_operator<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_operator	= data[pos];
						analysis	+= "correlation_operator<1>:" + value;
						analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//[robust_flags<2>]
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						robust_flags	= getStringToInt(value, false);
						analysis	+= "robust_flags<2>:" + value;
						analysis	+= " =>";
						if((robust_flags&0x1)!=0) {	//Early(0x1)
							analysis	+= "Early(0x1), ";
						}else if((robust_flags&0x2)!=0) {	//Split(0x2)
							analysis	+= "Split(0x2), ";
						}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
							analysis	+= "IsIidIs(0x4), ";
						}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
							analysis	+= "DontCheck(0x8), ";
						}
						analysis	+= "\n";

						pos	+= 2;


						//pointee_description<>
						value	= "";
						for(int i=pos+1-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	+= "pointee_description<>:" + value + "\n";

						pos	+= 1;
					}else {
						//simple_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						simple_type	= data[pos];
						analysis	+= "simple_type<1>:" + value;
						analysis	+= " =>" + matchNdrType(simple_type) + "\n";

						pos	+= 1;


						//byte_count_description<>
						value	= "";
						for(int i=pos+6-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	+= "byte_count_description<>:" + value;

						pos	+= 6;	// 4 or 6 bytes
					}
				}else if(data[pos]==0x1d || data[pos]==0x1e || data[pos]==0x1b || data[pos]==0x1c || data[pos]==0x1f || data[pos]==0x20) {	//	Fixed-sized Arrays, Conformant Array, Conformant Varying Array, Varying Array
					if(data[pos]==0x1d || data[pos]==0x1e) {	//Fixed-sized Arrays
						//array_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						array_type	= data[pos];
						analysis	+= "array_type<1>:" + value;
						if(array_type==0x1d) {	//FC_SMFARRAY
							analysis	+= " =>FC_SMFARRAY(0x1d)\n";
						}else {	//FC_LGFARRAY
							analysis	+= " =>FC_LGFARRAY(0x1e)\n";
						}

						pos	+= 1;


						//alignment<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						alignment	= data[pos];
						analysis	+= "alignment<1>:" + value;
						analysis	+= " =>" + alignment + "\n";

						pos	+= 1;


						if(array_type==0x1d) {	//FC_SMFARRAY
							//total_size<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							total_size	= getStringToInt(value, false);
							analysis	+= "total_size<2>:" + value;
							analysis	+= " =>" + total_size + " bytes\n";

							pos	+= 2;
						}else {	//FC_LGFARRAY
							//total_size<4>
							value	= "";
							for(int i=pos+4-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							total_size	= getStringToInt(value, false);
							analysis	+= "total_size<4>:" + value;
							analysis	+= " =>" + total_size + " bytes\n";

							pos	+= 4;
						}
					}else if(data[pos]==0x1b) {	//Conformant Array
						//array_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "array_type<1>:" + value;
						analysis	+= " =>FC_CARRAY(0x1b)\n";

						pos	+= 1;


						//alignment<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						alignment	= data[pos];
						analysis	+= "alignment<1>:" + value;
						analysis	+= " =>" + alignment + "\n";

						pos	+= 1;


						//element_size<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						element_size	= getStringToInt(value, false);
						analysis	+= "element_size<2>:" + value;
						analysis	+= " =>" + element_size + " bytes\n";

						pos	+= 2;


						//conformance_description<>
						//correlation_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_type	= data[pos];
						analysis	+= "correlation_type<1>:" + value;
						upper_4_bits	= (byte)(correlation_type & 0xf0);
						lower_4_bits	= (byte)(correlation_type & 0x0f);
						analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

						pos	+= 1;


						//correlation_operator<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_operator	= data[pos];
						analysis	+= "correlation_operator<1>:" + value;
						analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//[robust_flags<2>]
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						robust_flags	= getStringToInt(value, false);
						analysis	+= "robust_flags<2>:" + value;
						analysis	+= " =>";
						if((robust_flags&0x1)!=0) {	//Early(0x1)
							analysis	+= "Early(0x1), ";
						}else if((robust_flags&0x2)!=0) {	//Split(0x2)
							analysis	+= "Split(0x2), ";
						}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
							analysis	+= "IsIidIs(0x4), ";
						}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
							analysis	+= "DontCheck(0x8), ";
						}
						analysis	+= "\n";

						pos	+= 2;
					}else if(data[pos]==0x1c) {	//Conformant Varying Array
							//array_type<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							analysis	+= "array_type<1>:" + value;
							analysis	+= " =>FC_CVARRAY(0x1c)\n";

							pos	+= 1;


							//alignment<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							alignment	= data[pos];
							analysis	+= "alignment<1>:" + value;
							analysis	+= " =>" + alignment + "\n";

							pos	+= 1;


							//element_size<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							element_size	= getStringToInt(value, false);
							analysis	+= "element_size<2>:" + value;
							analysis	+= " =>" + element_size + " bytes\n";

							pos	+= 2;


							//conformance_description<>
							//correlation_type<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_type	= data[pos];
							analysis	+= "correlation_type<1>:" + value;
							upper_4_bits	= (byte)(correlation_type & 0xf0);
							lower_4_bits	= (byte)(correlation_type & 0x0f);
							analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

							pos	+= 1;


							//correlation_operator<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_operator	= data[pos];
							analysis	+= "correlation_operator<1>:" + value;
							analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

							pos	+= 1;


							//offset<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							offset	= getStringToInt(value, false);
							analysis	+= "offset<2>:" + value;
							analysis	+= " =>" + offset + "\n";

							pos	+= 2;


							//[robust_flags<2>]
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							robust_flags	= getStringToInt(value, false);
							analysis	+= "robust_flags<2>:" + value;
							analysis	+= " =>";
							if((robust_flags&0x1)!=0) {	//Early(0x1)
								analysis	+= "Early(0x1), ";
							}else if((robust_flags&0x2)!=0) {	//Split(0x2)
								analysis	+= "Split(0x2), ";
							}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
								analysis	+= "IsIidIs(0x4), ";
							}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
								analysis	+= "DontCheck(0x8), ";
							}
							analysis	+= "\n";

							pos	+= 2;


							//variance_description<>
							//correlation_type<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_type	= data[pos];
							analysis	+= "correlation_type<1>:" + value;
							upper_4_bits	= (byte)(correlation_type & 0xf0);
							lower_4_bits	= (byte)(correlation_type & 0x0f);
							analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

							pos	+= 1;


							//correlation_operator<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_operator	= data[pos];
							analysis	+= "correlation_operator<1>:" + value;
							analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

							pos	+= 1;


							//offset<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							offset	= getStringToInt(value, false);
							analysis	+= "offset<2>:" + value;
							analysis	+= " =>" + offset + "\n";

							pos	+= 2;


							//[robust_flags<2>]
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							robust_flags	= getStringToInt(value, false);
							analysis	+= "robust_flags<2>:" + value;
							analysis	+= " =>";
							if((robust_flags&0x1)!=0) {	//Early(0x1)
								analysis	+= "Early(0x1), ";
							}else if((robust_flags&0x2)!=0) {	//Split(0x2)
								analysis	+= "Split(0x2), ";
							}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
								analysis	+= "IsIidIs(0x4), ";
							}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
								analysis	+= "DontCheck(0x8), ";
							}
							analysis	+= "\n";

							pos	+= 2;
					}else if(data[pos]==0x1f || data[pos]==0x20) {	//Varying Array
						//array_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						array_type	= data[pos];
						analysis	+= "array_type<1>:" + value;
						if(array_type==0x1d) {	//FC_SMVARRAY
							analysis	+= " =>FC_SMVARRAY(0x1f)\n";
						}else {	//FC_LGVARRAY
							analysis	+= " =>FC_LGVARRAY(0x20)\n";
						}

						pos	+= 1;


						if(array_type==0x1f) {	//FC_SMVARRAY
							//total_size<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							total_size	= getStringToInt(value, false);
							analysis	+= "total_size<2>:" + value;
							analysis	+= " =>" + total_size + " bytes\n";

							pos	+= 2;


							//number_elements<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							number_elements	= getStringToInt(value, false);
							analysis	+= "number_elements<2>:" + value;
							analysis	+= " =>" + number_elements + "\n";

							pos	+= 2;
						}else {	//FC_LGVARRAY
							//total_size<4>
							value	= "";
							for(int i=pos+4-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							total_size	= getStringToInt(value, false);
							analysis	+= "total_size<4>:" + value;
							analysis	+= " =>" + total_size + " bytes\n";

							pos	+= 4;


							//number_elements<4>
							value	= "";
							for(int i=pos+4-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							number_elements	= getStringToInt(value, false);
							analysis	+= "number_elements<4>:" + value;
							analysis	+= " =>" + number_elements + "\n";

							pos	+= 2;
						}


						//element_size<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						element_size	= getStringToInt(value, false);
						analysis	+= "element_size<2>:" + value;
						analysis	+= " =>" + element_size + " bytes\n";

						pos	+= 2;


						if(array_type==0x1f) {	//FC_SMVARRAY
							//variance_description<>
							//correlation_type<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_type	= data[pos];
							analysis	+= "correlation_type<1>:" + value;
							upper_4_bits	= (byte)(correlation_type & 0xf0);
							lower_4_bits	= (byte)(correlation_type & 0x0f);
							analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

							pos	+= 1;


							//correlation_operator<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_operator	= data[pos];
							analysis	+= "correlation_operator<1>:" + value;
							analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

							pos	+= 1;


							//offset<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							offset	= getStringToInt(value, false);
							analysis	+= "offset<2>:" + value;
							analysis	+= " =>" + offset + "\n";

							pos	+= 2;


							//[robust_flags<2>]
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							robust_flags	= getStringToInt(value, false);
							analysis	+= "robust_flags<2>:" + value;
							analysis	+= " =>";
							if((robust_flags&0x1)!=0) {	//Early(0x1)
								analysis	+= "Early(0x1), ";
							}else if((robust_flags&0x2)!=0) {	//Split(0x2)
								analysis	+= "Split(0x2), ";
							}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
								analysis	+= "IsIidIs(0x4), ";
							}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
								analysis	+= "DontCheck(0x8), ";
							}
							analysis	+= "\n";

							pos	+= 2;
						}else {	//FC_LGVARRAY
							//variance_description<4>
							//correlation_type<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_type	= data[pos];
							analysis	+= "correlation_type<1>:" + value;
							upper_4_bits	= (byte)(correlation_type & 0xf0);
							lower_4_bits	= (byte)(correlation_type & 0x0f);
							analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

							pos	+= 1;


							//correlation_operator<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							correlation_operator	= data[pos];
							analysis	+= "correlation_operator<1>:" + value;
							analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

							pos	+= 1;


							//offset<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							offset	= getStringToInt(value, false);
							analysis	+= "offset<2>:" + value;
							analysis	+= " =>" + offset + "\n";

							pos	+= 2;


/*							//[robust_flags<2>]
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							robust_flags	= getStringToInt(value, false);
							analysis	+= "robust_flags<2>:" + value;
							analysis	+= " =>";
							if((robust_flags&0x1)!=0) {	//Early(0x1)
								analysis	+= "Early(0x1), ";
							}else if((robust_flags&0x2)!=0) {	//Split(0x2)
								analysis	+= "Split(0x2), ";
							}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
								analysis	+= "IsIidIs(0x4), ";
							}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
								analysis	+= "DontCheck(0x8), ";
							}
							analysis	+= "\n";

							pos	+= 2;*/
						}
					}


					if(data[pos]==0x4b) {	//[pointer_layout<>]
						//FC_PP
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PP:" + value + "\n";

						pos	+= 1;


						//FC_PAD
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD:" + value + "\n";

						pos	+= 1;


						//{ pointer_instance_layout<> }*
						while(data[pos]==0x46 || data[pos]==0x47 || data[pos]==0x48) {
							analysis	+= "pointer_instance_layout<>[" + pointer_instance_layout_count + "]\n";

							if(data[pos]==0x46) {	//FC_NO_REPEAT
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_NO_REPEAT:" + value + "\n";

								pos	+= 1;


								//FC_PAD
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_PAD:" + value + "\n";

								pos	+= 1;


								//pointer_instance<8>
								//offset_to_pointer_in_memory<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_pointer_in_memory	= getStringToInt(value, false);
								analysis	+= "offset_to_pointer_in_memory<2>:" + value;
								off			= pos + offset_to_pointer_in_memory - basePos;
								analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

								if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
									offsetTable.add(off);
									ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
								}

								pos	+= 2;


								//offset_to_pointer_in_buffer<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_pointer_in_buffer	= getStringToInt(value, false);
								analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
								off			= pos + offset_to_pointer_in_buffer - basePos;
								analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

								if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
									offsetTable.add(off);
									ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
								}

								pos	+= 2;


								//pointer_description<4>
								value	= "";
								for(int i=pos+4-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								analysis	+= "pointer_description<4>:" + value + "\n";

								pos	+= 4;
							}else if(data[pos]==0x47) {	//FC_FIXED_REPEAT
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_FIXED_REPEAT:" + value + "\n";

								pos	+= 1;


								//FC_PAD
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_PAD:" + value + "\n";

								pos	+= 1;


								//iterations<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								iterations	= getStringToInt(value, false);
								analysis	+= "iterations<2>:" + value;
								analysis	+= " =>" + iterations + "\n";

								pos	+= 2;


								//increment<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								increment	= getStringToInt(value, false);
								analysis	+= "increment<2>:" + value;
								analysis	+= " =>" + increment + "\n";

								pos	+= 2;


								//offset_to_array<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_array	= getStringToInt(value, false);
								analysis	+= "offset_to_array<2>:" + value;
								analysis	+= " =>" + offset_to_array + "\n";

								pos	+= 2;


								//number_of_pointers<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								number_of_pointers	= getStringToInt(value, false);
								analysis	+= "number_of_pointers<2>:" + value;
								analysis	+= " =>" + number_of_pointers + "\n";

								pos	+= 2;


								for(int j=0; j<number_of_pointers; j++) {
									//pointer_instance<8>
									analysis	+= "pointer_instance<8>[" + j + "]\n";

									//offset_to_pointer_in_memory<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_memory	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_memory<2>:" + value;
									off			= pos + offset_to_pointer_in_memory - basePos;
									analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//offset_to_pointer_in_buffer<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_buffer	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
									off			= pos + offset_to_pointer_in_buffer - basePos;
									analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//pointer_description<4>
									value	= "";
									for(int i=pos+4-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									analysis	+= "pointer_description<4>:" + value + "\n";

									pos	+= 4;
								}
							}else if(data[pos]==0x48) {	//FC_VARIABLE_REPEAT
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_VARIABLE_REPEAT:" + value + "\n";

								pos	+= 1;


								if(data[pos]==0x49) {	//FC_FIXED_OFFSET
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_FIXED_OFFSET:" + value + "\n";

									pos	+= 1;
								}else if(data[pos]==0x4a) {	//FC_VARIABLE_OFFSET
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_VARIABLE_OFFSET:" + value + "\n";

									pos	+= 1;
								}else {	//unknown
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "unknown:" + value + "\n";

									pos	+= 1;
								}


								//increment<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								increment	= getStringToInt(value, false);
								analysis	+= "increment<2>:" + value;
								analysis	+= " =>" + increment + "\n";

								pos	+= 2;


								//offset_to_array<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_array	= getStringToInt(value, false);
								analysis	+= "offset_to_array<2>:" + value;
								analysis	+= " =>" + offset_to_array + "\n";

								pos	+= 2;


								//number_of_pointers<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								number_of_pointers	= getStringToInt(value, false);
								analysis	+= "number_of_pointers<2>:" + value;
								analysis	+= " =>" + number_of_pointers + "\n";

								pos	+= 2;


								for(int j=0; j<number_of_pointers; j++) {
									//pointer_instance<8>
									analysis	+= "pointer_instance<8>[" + j + "]\n";

									//offset_to_pointer_in_memory<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_memory	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_memory<2>:" + value;
									off			= pos + offset_to_pointer_in_memory - basePos;
									analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//offset_to_pointer_in_buffer<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_buffer	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
									off			= pos + offset_to_pointer_in_buffer - basePos;
									analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//pointer_description<4>
									value	= "";
									for(int i=pos+4-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									analysis	+= "pointer_description<4>:" + value + "\n";

									pos	+= 4;
								}
							}

							pointer_instance_layout_count++;
						}


						//FC_END
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_END:" + value + "\n";

						pos	+= 1;
					}


					//element_description<>
					element_description_count	= 0;
					while(data[pos]!=0x5b) {	//FC_END(0x5b)
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						element_description	= data[pos];
						analysis	+= "element_description<>[" + element_description_count + "]:" + value;
						analysis	+= " =>" + matchNdrType(element_description) + "\n";

						pos	+= 1;
						element_description_count	+= 1;
					}

					//FC_END
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "FC_END:" + value + "\n";

					pos	+= 1;
				}else if(data[pos]==0x21) {	//Complex Arrays
					//array_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "array_type<1>:" + value;
					analysis	+= " =>FC_BOGUS_ARRAY(0x21)\n";

					pos	+= 1;


					//alignment<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					alignment	= data[pos];
					analysis	+= "alignment<1>:" + value;
					analysis	+= " =>" + alignment + "\n";

					pos	+= 1;


					//number_elements<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					number_elements	= getStringToInt(value, false);
					analysis	+= "number_elements<2>:" + value;
					analysis	+= " =>" + number_elements + "\n";

					pos	+= 2;


					//conformance_description<>
					//correlation_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					correlation_type	= data[pos];
					analysis	+= "correlation_type<1>:" + value;
					upper_4_bits	= (byte)(correlation_type & 0xf0);
					lower_4_bits	= (byte)(correlation_type & 0x0f);
					analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

					pos	+= 1;


					//correlation_operator<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					correlation_operator	= data[pos];
					analysis	+= "correlation_operator<1>:" + value;
					analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

					pos	+= 1;


					//offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset	= getStringToInt(value, false);
					analysis	+= "offset<2>:" + value;
					analysis	+= " =>" + offset + "\n";

					pos	+= 2;


					//[robust_flags<2>]
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					robust_flags	= getStringToInt(value, false);
					analysis	+= "robust_flags<2>:" + value;
					analysis	+= " =>";
					if((robust_flags&0x1)!=0) {	//Early(0x1)
						analysis	+= "Early(0x1), ";
					}else if((robust_flags&0x2)!=0) {	//Split(0x2)
						analysis	+= "Split(0x2), ";
					}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
						analysis	+= "IsIidIs(0x4), ";
					}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
						analysis	+= "DontCheck(0x8), ";
					}
					analysis	+= "\n";

					pos	+= 2;


					//variance_description<>
					//correlation_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					correlation_type	= data[pos];
					analysis	+= "correlation_type<1>:" + value;
					upper_4_bits	= (byte)(correlation_type & 0xf0);
					lower_4_bits	= (byte)(correlation_type & 0x0f);
					analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

					pos	+= 1;


					//correlation_operator<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					correlation_operator	= data[pos];
					analysis	+= "correlation_operator<1>:" + value;
					analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

					pos	+= 1;


					//offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset	= getStringToInt(value, false);
					analysis	+= "offset<2>:" + value;
					analysis	+= " =>" + offset + "\n";

					pos	+= 2;


					//[robust_flags<2>]
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					robust_flags	= getStringToInt(value, false);
					analysis	+= "robust_flags<2>:" + value;
					analysis	+= " =>";
					if((robust_flags&0x1)!=0) {	//Early(0x1)
						analysis	+= "Early(0x1), ";
					}else if((robust_flags&0x2)!=0) {	//Split(0x2)
						analysis	+= "Split(0x2), ";
					}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
						analysis	+= "IsIidIs(0x4), ";
					}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
						analysis	+= "DontCheck(0x8), ";
					}
					analysis	+= "\n";

					pos	+= 2;


					//element_description<>
					element_description_count	= 0;
					while(data[pos]!=0x5b) {	//FC_END
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						element_description	= data[pos];
						analysis	+= "element_description<>[" + element_description_count + "]:" + value;
						analysis	+= " =>" + matchNdrType(element_description) + "\n";

						pos	+= 1;
						element_description_count	+= 1;
					}

					//FC_END
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "FC_END:" + value + "\n";

					pos	+= 1;
				}else if(data[pos]==0x26 || data[pos]==0x29) {	//Nonconformant Strings
					//string_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					string_type	= data[pos];
					analysis	+= "string_type<1>:" + value;
					if(string_type==0x26) {	//FC_CSTRING
						analysis	+= " =>FC_CSTRING(0x26)\n";
					}else {	//FC_WSTRING
						analysis	+= " =>FC_WSTRING(0x29)\n";
					}

					pos	+= 1;


					//FC_PAD
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "FC_PAD:" + value + "\n";

					pos	+= 1;


					//string_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					string_size	= getStringToInt(value, false);
					analysis	+= "string_size<2>:" + value;
					analysis	+= " =>" + string_size + " bytes\n";

					pos	+= 2;
				}else if(data[pos]==0x22 || data[pos]==0x25) {	//Conformant Strings
					//string_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					string_type	= data[pos];
					analysis	+= "string_type<1>:" + value;
					if(string_type==0x22) {	//FC_C_CSTRING
						analysis	+= " =>FC_C_CSTRING(0x22)\n";
					}else {	//FC_C_WSTRING
						analysis	+= " =>FC_C_WSTRING(0x25)\n";
					}

					pos	+= 1;


					if(data[pos]==0x44)	{	//FC_STRING_SIZED
						//FC_STRING_SIZED
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_STRING_SIZED:" + value + "\n";

						pos	+= 1;


						//conformance_description<>
						//correlation_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_type	= data[pos];
						analysis	+= "correlation_type<1>:" + value;
						upper_4_bits	= (byte)(correlation_type & 0xf0);
						lower_4_bits	= (byte)(correlation_type & 0x0f);
						analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

						pos	+= 1;


						//correlation_operator<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_operator	= data[pos];
						analysis	+= "correlation_operator<1>:" + value;
						analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//[robust_flags<2>]
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						robust_flags	= getStringToInt(value, false);
						analysis	+= "robust_flags<2>:" + value;
						analysis	+= " =>";
						if((robust_flags&0x1)!=0) {	//Early(0x1)
							analysis	+= "Early(0x1), ";
						}else if((robust_flags&0x2)!=0) {	//Split(0x2)
							analysis	+= "Split(0x2), ";
						}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
							analysis	+= "IsIidIs(0x4), ";
						}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
							analysis	+= "DontCheck(0x8), ";
						}
						analysis	+= "\n";

						pos	+= 2;
					}else {
						//FC_PAD
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD:" + value + "\n";

						pos	+= 1;
					}
				}else if(data[pos]==0x28 || data[pos]==0x24) {	//Structure Strings
					//string_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					string_type	= data[pos];
					analysis	+= "string_type<1>:" + value;
					if(string_type==0x28) {	//FC_C_SSTRING
						analysis	+= " =>FC_C_SSTRING(0x28)\n";
					}else {	//FC_C_SSTRING
						analysis	+= " =>FC_C_SSTRING(0x24)\n";
					}

					pos	+= 1;


					//element_size<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					element_size	= getStringToInt(value, false);
					analysis	+= "element_size<1>:" + value;
					analysis	+= " =>" + element_size + "bytes \n";

					pos	+= 1;


					if(string_type==0x24) {
						//FC_STRING_SIZED
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_STRING_SIZED:" + value + "\n";

						pos	+= 1;


						//FC_PAD
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD:" + value + "\n";

						pos	+= 1;


						//conformance_description<>
						//correlation_type<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_type	= data[pos];
						analysis	+= "correlation_type<1>:" + value;
						upper_4_bits	= (byte)(correlation_type & 0xf0);
						lower_4_bits	= (byte)(correlation_type & 0x0f);
						analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

						pos	+= 1;


						//correlation_operator<1>
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						correlation_operator	= data[pos];
						analysis	+= "correlation_operator<1>:" + value;
						analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

						pos	+= 1;


						//offset<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset	= getStringToInt(value, false);
						analysis	+= "offset<2>:" + value;
						analysis	+= " =>" + offset + "\n";

						pos	+= 2;


						//[robust_flags<2>]
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						robust_flags	= getStringToInt(value, false);
						analysis	+= "robust_flags<2>:" + value;
						analysis	+= " =>";
						if((robust_flags&0x1)!=0) {	//Early(0x1)
							analysis	+= "Early(0x1), ";
						}else if((robust_flags&0x2)!=0) {	//Split(0x2)
							analysis	+= "Split(0x2), ";
						}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
							analysis	+= "IsIidIs(0x4), ";
						}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
							analysis	+= "DontCheck(0x8), ";
						}
						analysis	+= "\n";

						pos	+= 2;
					}
				}else if(data[pos]==0x15 || data[pos]==0x16 || data[pos]==0x17 || data[pos]==0x18 || data[pos]==0x19) {	//Simple Structure, Simple Structure with Pointers, Conformant Structure, Conformant Structure with Pointers, Conformant Varying Structure (with or without Pointers)
					//structure_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					structure_type	= data[pos];
					analysis	+= "structure_type<1>:" + value;
					if(structure_type==0x15) {	//FC_STRUCT
						analysis	+= " =>FC_STRUCT(0x15)\n";
					}else if(structure_type==0x16){	//FC_PSTRUCT
						analysis	+= " =>FC_PSTRUCT(0x16)\n";
					}else if(structure_type==0x17){	//FC_CSTRUCT
						analysis	+= " =>FC_CSTRUCT(0x17)\n";
					}else if(structure_type==0x18){	//FC_CPSTRUCT
						analysis	+= " =>FC_CPSTRUCT(0x18)\n";
					}else if(structure_type==0x19){	//FC_CVSTRUCT
						analysis	+= " =>FC_CSTRUCT(0x19)\n";
					}

					pos	+= 1;


					//alignment<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					alignment	= data[pos];
					analysis	+= "alignment<1>:" + value;
					analysis	+= " =>" + alignment + "\n";

					pos	+= 1;


					//memory_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					memory_size	= getStringToInt(value, false);
					analysis	+= "memory_size<2>:" + value;
					analysis	+= " =>" + memory_size + " bytes\n";

					pos	+= 2;


					if(structure_type==0x17 || structure_type==0x18 || structure_type==0x19) {	//FC_CSTRUCT, FC_CPSTRUCT, FC_CVSTRUCT
						//offset_to_array_description<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset_to_array_description	= getStringToInt(value, false);
						analysis	+= "offset_to_array_description<2>:" + value;
						off			= pos + offset_to_array_description - basePos;
						analysis	+= " =>" + offset_to_array_description + " =>TypeFormat[" + off + "]\n";

						if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
							offsetTable.add(off);
							ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
						}

						pos	+= 2;
					}

					if(structure_type==0x16 || structure_type==0x18 || structure_type==0x19){	//FC_PSTRUCT, FC_CPSTRUCT, FC_CVSTRUCT
						//pointer_layout<>
						if(data[pos]==0x4b) {	//[pointer_layout<>]
							//FC_PP
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							analysis	+= "FC_PP:" + value + "\n";

							pos	+= 1;


							//FC_PAD
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							analysis	+= "FC_PAD:" + value + "\n";

							pos	+= 1;


							//{ pointer_instance_layout<> }*
							while(data[pos]==0x46 || data[pos]==0x47 || data[pos]==0x48) {
								analysis	+= "pointer_instance_layout<>[" + pointer_instance_layout_count + "]\n";

								if(data[pos]==0x46) {	//FC_NO_REPEAT
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_NO_REPEAT:" + value + "\n";

									pos	+= 1;


									//FC_PAD
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_PAD:" + value + "\n";

									pos	+= 1;


									//pointer_instance<8>
									//offset_to_pointer_in_memory<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_memory	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_memory<2>:" + value;
									off			= pos + offset_to_pointer_in_memory - basePos;
									analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//offset_to_pointer_in_buffer<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_buffer	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
									off			= pos + offset_to_pointer_in_buffer - basePos;
									analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//pointer_description<4>
									value	= "";
									for(int i=pos+4-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									analysis	+= "pointer_description<4>:" + value + "\n";

									pos	+= 4;
								}else if(data[pos]==0x47) {	//FC_FIXED_REPEAT
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_FIXED_REPEAT:" + value + "\n";

									pos	+= 1;


									//FC_PAD
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_PAD:" + value + "\n";

									pos	+= 1;


									//iterations<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									iterations	= getStringToInt(value, false);
									analysis	+= "iterations<2>:" + value;
									analysis	+= " =>" + iterations + "\n";

									pos	+= 2;


									//increment<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									increment	= getStringToInt(value, false);
									analysis	+= "increment<2>:" + value;
									analysis	+= " =>" + increment + "\n";

									pos	+= 2;


									//offset_to_array<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_array	= getStringToInt(value, false);
									analysis	+= "offset_to_array<2>:" + value;
									analysis	+= " =>" + offset_to_array + "\n";

									pos	+= 2;


									//number_of_pointers<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									number_of_pointers	= getStringToInt(value, false);
									analysis	+= "number_of_pointers<2>:" + value;
									analysis	+= " =>" + number_of_pointers + "\n";

									pos	+= 2;


									for(int j=0; j<number_of_pointers; j++) {
										//pointer_instance<8>
										analysis	+= "pointer_instance<8>[" + j + "]\n";

										//offset_to_pointer_in_memory<2>
										value	= "";
										for(int i=pos+2-1; i>=pos; i--){
											value	+= String.format("%02X", data[i]).toUpperCase();
										}
										offset_to_pointer_in_memory	= getStringToInt(value, false);
										analysis	+= "offset_to_pointer_in_memory<2>:" + value;
										off			= pos + offset_to_pointer_in_memory - basePos;
										analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

										if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
											offsetTable.add(off);
											ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
										}

										pos	+= 2;


										//offset_to_pointer_in_buffer<2>
										value	= "";
										for(int i=pos+2-1; i>=pos; i--){
											value	+= String.format("%02X", data[i]).toUpperCase();
										}
										offset_to_pointer_in_buffer	= getStringToInt(value, false);
										analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
										off			= pos + offset_to_pointer_in_buffer - basePos;
										analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

										if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
											offsetTable.add(off);
											ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
										}

										pos	+= 2;


										//pointer_description<4>
										value	= "";
										for(int i=pos+4-1; i>=pos; i--){
											value	+= String.format("%02X", data[i]).toUpperCase();
										}
										analysis	+= "pointer_description<4>:" + value + "\n";

										pos	+= 4;
									}
								}else if(data[pos]==0x48) {	//FC_VARIABLE_REPEAT
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_VARIABLE_REPEAT:" + value + "\n";

									pos	+= 1;


									if(data[pos]==0x49) {	//FC_FIXED_OFFSET
										value	= "";
										value	+= String.format("%02X", data[pos]).toUpperCase();
										analysis	+= "FC_FIXED_OFFSET:" + value + "\n";

										pos	+= 1;
									}else if(data[pos]==0x4a) {	//FC_VARIABLE_OFFSET
										value	= "";
										value	+= String.format("%02X", data[pos]).toUpperCase();
										analysis	+= "FC_VARIABLE_OFFSET:" + value + "\n";

										pos	+= 1;
									}else {	//unknown
										value	= "";
										value	+= String.format("%02X", data[pos]).toUpperCase();
										analysis	+= "unknown:" + value + "\n";

										pos	+= 1;
									}


									//increment<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									increment	= getStringToInt(value, false);
									analysis	+= "increment<2>:" + value;
									analysis	+= " =>" + increment + "\n";

									pos	+= 2;


									//offset_to_array<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_array	= getStringToInt(value, false);
									analysis	+= "offset_to_array<2>:" + value;
									analysis	+= " =>" + offset_to_array + "\n";

									pos	+= 2;


									//number_of_pointers<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									number_of_pointers	= getStringToInt(value, false);
									analysis	+= "number_of_pointers<2>:" + value;
									analysis	+= " =>" + number_of_pointers + "\n";

									pos	+= 2;


									for(int j=0; j<number_of_pointers; j++) {
										//pointer_instance<8>
										analysis	+= "pointer_instance<8>[" + j + "]\n";

										//offset_to_pointer_in_memory<2>
										value	= "";
										for(int i=pos+2-1; i>=pos; i--){
											value	+= String.format("%02X", data[i]).toUpperCase();
										}
										offset_to_pointer_in_memory	= getStringToInt(value, false);
										analysis	+= "offset_to_pointer_in_memory<2>:" + value;
										off			= pos + offset_to_pointer_in_memory - basePos;
										analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

										if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
											offsetTable.add(off);
											ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
										}

										pos	+= 2;


										//offset_to_pointer_in_buffer<2>
										value	= "";
										for(int i=pos+2-1; i>=pos; i--){
											value	+= String.format("%02X", data[i]).toUpperCase();
										}
										offset_to_pointer_in_buffer	= getStringToInt(value, false);
										analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
										off			= pos + offset_to_pointer_in_buffer - basePos;
										analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

										if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
											offsetTable.add(off);
											ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
										}

										pos	+= 2;


										//pointer_description<4>
										value	= "";
										for(int i=pos+4-1; i>=pos; i--){
											value	+= String.format("%02X", data[i]).toUpperCase();
										}
										analysis	+= "pointer_description<4>:" + value + "\n";

										pos	+= 4;
									}
								}

								pointer_instance_layout_count++;
							}


							//FC_END
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							analysis	+= "FC_END:" + value + "\n";

							pos	+= 1;
						}
					}

					if(structure_type==0x15 || structure_type==0x16 || structure_type==0x17 || structure_type==0x18) {	//FC_STRUCT, FC_PSTRUCT, FC_CSTRUCT, FC_CPSTRUCT
						//member_layout<>
						member_layout_index	= 0;

						while(data[pos]!=0x5b) {	//FC_END
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							member_layout	= data[pos];
							analysis	+= "member_layout<>[" + member_layout_index + "]:" + value;
							analysis	+= " =>" + matchNdrType(member_layout) + "\n";

							pos	+= 1;
							member_layout_index	+= 1;


							if(member_layout==0x4c) {	//FC_EMBEDDED_COMPLEX
								//FC_EMBEDDED_COMPLEX
								//memory_pad<1>
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "memory_pad<1>:" + value + "\n";

								pos	+= 1;
								member_layout_index	+= 1;


								//offset_to_description<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_description	= getStringToInt(value, false);
								analysis	+= "offset_to_description<2>:" + value;
								off			= pos + offset_to_description - basePos;
								analysis	+= " =>" + offset_to_description + " =>TypeFormat[" + off + "]\n";

								if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
									offsetTable.add(off);
									ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
								}

								pos	+= 2;
								member_layout_index	+= 2;
							}
						}
					}else if(structure_type==0x19) {	//FC_CVSTRUCT
						//layout<>
						layout_index	= 0;

						while(data[pos]!=0x5b) {	//FC_END
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							layout	= data[pos];
							analysis	+= "layout<>[" + layout_index + "]:" + value;
							analysis	+= " =>" + matchNdrType(layout) + "\n";

							pos	+= 1;
							layout_index	+= 1;


							if(layout==0x4c) {	//FC_EMBEDDED_COMPLEX
								//FC_EMBEDDED_COMPLEX
								//memory_pad<1>
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "memory_pad<1>:" + value + "\n";

								pos	+= 1;
								layout_index	+= 1;


								//offset_to_description<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_description	= getStringToInt(value, false);
								analysis	+= "offset_to_description<2>:" + value;
								off			= pos + offset_to_description - basePos;
								analysis	+= " =>" + offset_to_description + " =>TypeFormat[" + off + "]\n";

								if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
									offsetTable.add(off);
									ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
								}

								pos	+= 2;
								layout_index	+= 2;
							}
						}
					}

					//FC_END
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "FC_END:" + value + "\n";

					pos	+= 1;
				}else if(data[pos]==0xb1) {	//Hard Structure
					//structure_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					structure_type	= data[pos];
					analysis	+= "structure_type<1>:" + value;
					analysis	+= " =>FC_HARD_STRUCT(0xb1)\n";

					pos	+= 1;


					//alignment<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					alignment	= data[pos];
					analysis	+= "alignment<1>:" + value;
					analysis	+= " =>" + alignment + "\n";

					pos	+= 1;


					//memory_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					memory_size	= getStringToInt(value, false);
					analysis	+= "memory_size<2>:" + value;
					analysis	+= " =>" + memory_size + " bytes\n";

					pos	+= 2;


					//reserved<4>
					value	= "";
					for(int i=pos+4-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	+= "reserved<4>:" + value + "\n";

					pos	+= 4;


					//enum_offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					enum_offset	= getStringToInt(value, false);
					analysis	+= "enum_offset<2>:" + value;
					analysis	+= " =>" + enum_offset + "\n";

					pos	+= 2;


					//copy_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					copy_size	= getStringToInt(value, false);
					analysis	+= "copy_size<2>:" + value;
					analysis	+= " =>" + copy_size + " bytes\n";

					pos	+= 2;


					//mem_copy_incr<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					mem_copy_incr	= getStringToInt(value, false);
					analysis	+= "mem_copy_incr<2>:" + value;
					analysis	+= " =>" + mem_copy_incr + " bytes\n";

					pos	+= 2;


					//union_description_offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					union_description_offset	= getStringToInt(value, false);
					analysis	+= "union_description_offset<2>:" + value;
					off			= pos + union_description_offset - basePos;
					analysis	+= " =>" + union_description_offset + " =>TypeFormat[" + off + "]\n";

					if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
						offsetTable.add(off);
						ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
					}

					pos	+= 2;


					//member_layout<>
					member_layout_index	= 0;

					while(data[pos]!=0x5b) {	//FC_END
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						member_layout	= data[pos];
						analysis	+= "member_layout<>[" + member_layout_index + "]:" + value;
						analysis	+= " =>" + matchNdrType(member_layout) + "\n";

						pos	+= 1;
						member_layout_index	+= 1;


						if(member_layout==0x4c) {	//FC_EMBEDDED_COMPLEX
							//FC_EMBEDDED_COMPLEX
							//memory_pad<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							analysis	+= "memory_pad<1>:" + value + "\n";

							pos	+= 1;
							member_layout_index	+= 1;


							//offset_to_description<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							offset_to_description	= getStringToInt(value, false);
							analysis	+= "offset_to_description<2>:" + value;
							off			= pos + offset_to_description - basePos;
							analysis	+= " =>" + offset_to_description + " =>TypeFormat[" + off + "]\n";

							if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
								offsetTable.add(off);
								ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
							}

							pos	+= 2;
							member_layout_index	+= 2;
						}
					}


					//FC_END
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "FC_END:" + value + "\n";

					pos	+= 1;
				}else if(data[pos]==0x1a) {	//Complex Structure
					//structure_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					structure_type	= data[pos];
					analysis	+= "structure_type<1>:" + value;
					analysis	+= " =>FC_BOGUS_STRUCT(0x1a)\n";

					pos	+= 1;


					//alignment<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					alignment	= data[pos];
					analysis	+= "alignment<1>:" + value;
					analysis	+= " =>" + alignment + "\n";

					pos	+= 1;


					//memory_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					memory_size	= getStringToInt(value, false);
					analysis	+= "memory_size<2>:" + value;
					analysis	+= " =>" + memory_size + " bytes\n";

					pos	+= 2;


					//offset_to_conformant_array_description<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset_to_conformant_array_description	= getStringToInt(value, false);
					analysis	+= "offset_to_conformant_array_description<2>:" + value;
					off			= pos + offset_to_conformant_array_description - basePos;
					analysis	+= " =>" + offset_to_conformant_array_description + " =>TypeFormat[" + off + "]\n";

					if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
						offsetTable.add(off);
						ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
					}

					pos	+= 2;


					//offset_to_pointer_layout<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset_to_pointer_layout	= getStringToInt(value, false);
					analysis	+= "offset_to_pointer_layout<2>:" + value;
					off			= pos + offset_to_pointer_layout - basePos;
					analysis	+= " =>" + offset_to_pointer_layout + " =>TypeFormat[" + off + "]\n";

					if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
						offsetTable.add(off);
						ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
					}

					pos	+= 2;


					//member_layout<>
					member_layout_index	= 0;

					while(data[pos]!=0x5b) {	//FC_END
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						member_layout	= data[pos];
						analysis	+= "member_layout<>[" + member_layout_index + "]:" + value;
						analysis	+= " =>" + matchNdrType(member_layout) + "\n";

						pos	+= 1;
						member_layout_index	+= 1;


						if(member_layout==0x4c) {	//FC_EMBEDDED_COMPLEX
							//FC_EMBEDDED_COMPLEX
							//memory_pad<1>
							value	= "";
							value	+= String.format("%02X", data[pos]).toUpperCase();
							analysis	+= "memory_pad<1>:" + value + "\n";

							pos	+= 1;
							member_layout_index	+= 1;


							//offset_to_description<2>
							value	= "";
							for(int i=pos+2-1; i>=pos; i--){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							offset_to_description	= getStringToInt(value, false);
							analysis	+= "offset_to_description<2>:" + value;
							off			= pos + offset_to_description - basePos;
							analysis	+= " =>" + offset_to_description + " =>TypeFormat[" + off + "]\n";

							if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
								offsetTable.add(off);
								ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
							}

							pos	+= 2;
							member_layout_index	+= 2;
						}
					}


					//FC_END
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					analysis	+= "FC_END:" + value + "\n";

					pos	+= 1;


					//pointer_layout<>
					if(data[pos]==0x4b) {	//[pointer_layout<>]
						//FC_PP
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PP:" + value + "\n";

						pos	+= 1;


						//FC_PAD
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_PAD:" + value + "\n";

						pos	+= 1;


						//{ pointer_instance_layout<> }*
						while(data[pos]==0x46 || data[pos]==0x47 || data[pos]==0x48) {
							analysis	+= "pointer_instance_layout<>[" + pointer_instance_layout_count + "]\n";

							if(data[pos]==0x46) {	//FC_NO_REPEAT
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_NO_REPEAT:" + value + "\n";

								pos	+= 1;


								//FC_PAD
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_PAD:" + value + "\n";

								pos	+= 1;


								//pointer_instance<8>
								//offset_to_pointer_in_memory<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_pointer_in_memory	= getStringToInt(value, false);
								analysis	+= "offset_to_pointer_in_memory<2>:" + value;
								off			= pos + offset_to_pointer_in_memory - basePos;
								analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

								if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
									offsetTable.add(off);
									ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
								}

								pos	+= 2;


								//offset_to_pointer_in_buffer<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_pointer_in_buffer	= getStringToInt(value, false);
								analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
								off			= pos + offset_to_pointer_in_buffer - basePos;
								analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

								if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
									offsetTable.add(off);
									ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
								}

								pos	+= 2;


								//pointer_description<4>
								value	= "";
								for(int i=pos+4-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								analysis	+= "pointer_description<4>:" + value + "\n";

								pos	+= 4;
							}else if(data[pos]==0x47) {	//FC_FIXED_REPEAT
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_FIXED_REPEAT:" + value + "\n";

								pos	+= 1;


								//FC_PAD
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_PAD:" + value + "\n";

								pos	+= 1;


								//iterations<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								iterations	= getStringToInt(value, false);
								analysis	+= "iterations<2>:" + value;
								analysis	+= " =>" + iterations + "\n";

								pos	+= 2;


								//increment<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								increment	= getStringToInt(value, false);
								analysis	+= "increment<2>:" + value;
								analysis	+= " =>" + increment + "\n";

								pos	+= 2;


								//offset_to_array<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_array	= getStringToInt(value, false);
								analysis	+= "offset_to_array<2>:" + value;
								analysis	+= " =>" + offset_to_array + "\n";

								pos	+= 2;


								//number_of_pointers<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								number_of_pointers	= getStringToInt(value, false);
								analysis	+= "number_of_pointers<2>:" + value;
								analysis	+= " =>" + number_of_pointers + "\n";

								pos	+= 2;


								for(int j=0; j<number_of_pointers; j++) {
									//pointer_instance<8>
									analysis	+= "pointer_instance<8>[" + j + "]\n";

									//offset_to_pointer_in_memory<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_memory	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_memory<2>:" + value;
									off			= pos + offset_to_pointer_in_memory - basePos;
									analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//offset_to_pointer_in_buffer<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_buffer	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
									off			= pos + offset_to_pointer_in_buffer - basePos;
									analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//pointer_description<4>
									value	= "";
									for(int i=pos+4-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									analysis	+= "pointer_description<4>:" + value + "\n";

									pos	+= 4;
								}
							}else if(data[pos]==0x48) {	//FC_VARIABLE_REPEAT
								value	= "";
								value	+= String.format("%02X", data[pos]).toUpperCase();
								analysis	+= "FC_VARIABLE_REPEAT:" + value + "\n";

								pos	+= 1;


								if(data[pos]==0x49) {	//FC_FIXED_OFFSET
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_FIXED_OFFSET:" + value + "\n";

									pos	+= 1;
								}else if(data[pos]==0x4a) {	//FC_VARIABLE_OFFSET
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "FC_VARIABLE_OFFSET:" + value + "\n";

									pos	+= 1;
								}else {	//unknown
									value	= "";
									value	+= String.format("%02X", data[pos]).toUpperCase();
									analysis	+= "unknown:" + value + "\n";

									pos	+= 1;
								}


								//increment<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								increment	= getStringToInt(value, false);
								analysis	+= "increment<2>:" + value;
								analysis	+= " =>" + increment + "\n";

								pos	+= 2;


								//offset_to_array<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								offset_to_array	= getStringToInt(value, false);
								analysis	+= "offset_to_array<2>:" + value;
								analysis	+= " =>" + offset_to_array + "\n";

								pos	+= 2;


								//number_of_pointers<2>
								value	= "";
								for(int i=pos+2-1; i>=pos; i--){
									value	+= String.format("%02X", data[i]).toUpperCase();
								}
								number_of_pointers	= getStringToInt(value, false);
								analysis	+= "number_of_pointers<2>:" + value;
								analysis	+= " =>" + number_of_pointers + "\n";

								pos	+= 2;


								for(int j=0; j<number_of_pointers; j++) {
									//pointer_instance<8>
									analysis	+= "pointer_instance<8>[" + j + "]\n";

									//offset_to_pointer_in_memory<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_memory	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_memory<2>:" + value;
									off			= pos + offset_to_pointer_in_memory - basePos;
									analysis	+= " =>" + offset_to_pointer_in_memory + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//offset_to_pointer_in_buffer<2>
									value	= "";
									for(int i=pos+2-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									offset_to_pointer_in_buffer	= getStringToInt(value, false);
									analysis	+= "offset_to_pointer_in_buffer<2>:" + value;
									off			= pos + offset_to_pointer_in_buffer - basePos;
									analysis	+= " =>" + offset_to_pointer_in_buffer + " =>TypeFormat[" + off + "]\n";

									if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
										offsetTable.add(off);
										ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
									}

									pos	+= 2;


									//pointer_description<4>
									value	= "";
									for(int i=pos+4-1; i>=pos; i--){
										value	+= String.format("%02X", data[i]).toUpperCase();
									}
									analysis	+= "pointer_description<4>:" + value + "\n";

									pos	+= 4;
								}
							}

							pointer_instance_layout_count++;
						}


						//FC_END
						value	= "";
						value	+= String.format("%02X", data[pos]).toUpperCase();
						analysis	+= "FC_END:" + value + "\n";

						pos	+= 1;
					}
				}else if(data[pos]==0x2a) {	//Encapsulated Unions
					//union_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					union_type	= data[pos];
					analysis	+= "union_type<1>:" + value;
					analysis	+= " =>FC_ENCAPSULATED_UNION(0x2a)\n";

					pos	+= 1;


					//switch_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					switch_type	= data[pos];
					upper_4_bits	= (byte)(switch_type & 0xf0);
					lower_4_bits	= (byte)(switch_type & 0x0f);
					analysis	+= "switch_type<1>:" + value;
					analysis	+= " =>memory_increment:" + upper_4_bits + ", switch_type:" + lower_4_bits + "\n";

					pos	+= 1;


					//memory_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					memory_size	= getStringToInt(value, false);
					analysis	+= "memory_size<2>:" + value;
					analysis	+= " =>" + memory_size + " bytes\n";

					pos	+= 2;


					//union_arm_selector<>
					//union_arms<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					union_arms	= getStringToInt(value, false);
					union_alignment	= (union_arms & 0xf000) >>> 12;
					arm_counter	= (union_arms &0xfff);
					analysis	+= "union_arms<2>:" + value;
					analysis	+= " =>alignment:" + union_alignment + "arm_counter:" + arm_counter +"\n";

					pos	+= 2;


					for(int j=0; j<arm_counter; j++) {
						//arm_case_value<4>
						value	= "";
						for(int i=pos+4-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						arm_case_value	= getStringToInt(value, false);
						analysis	+= "arm_case_value<4>[" + j + "]:" + value;
						analysis	+= " =>" + arm_case_value + "\n";

						pos	+= 4;


						//offset_to_arm_description<2>
						value	= "";
						for(int i=pos+2-1; i>=pos; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						offset_to_arm_description	= getStringToInt(value, false);
						analysis	+= "offset_to_arm_description<2>[" + j + "]:" + value;
						if((offset_to_arm_description&0xff00)==0x8000) {
							//FC_MAGIC_UNION_BYTE
							type	= (byte)(offset_to_arm_description&0xff);
							analysis	+= " =>FC_MAGIC_UNION_BYTE(0x80), " + matchNdrType(type) + "\n";
						}else {
							off			= pos + offset_to_arm_description - basePos;
							analysis	+= " =>" + offset_to_arm_description + " =>TypeFormat[" + off + "]\n";

							if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
								offsetTable.add(off);
								ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
							}
						}

						pos	+= 2;
					}


					//default_arm_description<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					default_arm_description	= getStringToInt(value, false);
					analysis	+= "default_arm_description<2>:" + value;
					if(default_arm_description==0) {
						analysis	+= " =>empty default\n";
					}else if(default_arm_description==0xffff) {
						analysis	+= " =>no default\n";
					}else if((default_arm_description&0xff00)==0x8000) {
						//FC_MAGIC_UNION_BYTE
						type	= (byte)(default_arm_description&0xff);
						analysis	+= " =>FC_MAGIC_UNION_BYTE(0x80), " + matchNdrType(type) + "\n";
					}else {
						off			= pos + default_arm_description - basePos;
						analysis	+= " =>" + default_arm_description + " =>TypeFormat[" + off + "]\n";

						if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
							offsetTable.add(off);
							ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
						}
					}

					pos	+= 2;
				}else if(data[pos]==0x2b) {	//Nonencapsulated Unions
					//union_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					union_type	= data[pos];
					analysis	+= "union_type<1>:" + value;
					analysis	+= " =>FC_NON_ENCAPSULATED_UNION(0x2b)\n";

					pos	+= 1;


					//switch_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					switch_type	= data[pos];
					upper_4_bits	= (byte)(switch_type & 0xf0);
					lower_4_bits	= (byte)(switch_type & 0x0f);
					analysis	+= "switch_type<1>:" + value;
					analysis	+= " =>memory_increment:" + upper_4_bits + ", switch_type:" + lower_4_bits + "\n";

					pos	+= 1;


					//switch_is_description<>
					//correlation_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					correlation_type	= data[pos];
					analysis	+= "correlation_type<1>:" + value;
					upper_4_bits	= (byte)(correlation_type & 0xf0);
					lower_4_bits	= (byte)(correlation_type & 0x0f);
					analysis	+= " =>" + matchCorrelationType(upper_4_bits) + ", " + matchNdrType(lower_4_bits) + "\n";

					pos	+= 1;


					//correlation_operator<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					correlation_operator	= data[pos];
					analysis	+= "correlation_operator<1>:" + value;
					analysis	+= " =>" + matchNdrType(correlation_operator) + "\n";

					pos	+= 1;


					//offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset	= getStringToInt(value, false);
					analysis	+= "offset<2>:" + value;
					analysis	+= " =>" + offset + "\n";

					pos	+= 2;


					//[robust_flags<2>]
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					robust_flags	= getStringToInt(value, false);
					analysis	+= "robust_flags<2>:" + value;
					analysis	+= " =>";
					if((robust_flags&0x1)!=0) {	//Early(0x1)
						analysis	+= "Early(0x1), ";
					}else if((robust_flags&0x2)!=0) {	//Split(0x2)
						analysis	+= "Split(0x2), ";
					}else if((robust_flags&0x4)!=0) {	//IsIidIs(0x4)
						analysis	+= "IsIidIs(0x4), ";
					}else if((robust_flags&0x8)!=0) {	//DontCheck(0x8)
						analysis	+= "DontCheck(0x8), ";
					}
					analysis	+= "\n";

					pos	+= 2;


					//offset_to_size_and_arm_description<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset_to_size_and_arm_description	= getStringToInt(value, false);
					analysis	+= "offset_to_size_and_arm_description<2>:" + value;
					off			= pos + offset_to_size_and_arm_description - basePos;
					analysis	+= " =>" + offset_to_size_and_arm_description + " =>TypeFormat[" + off + "]\n";

					if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
						offsetTable.add(off);
						ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
					}

					pos	+= 2;
				}else if(data[pos]==0x2d || data[pos]==0x2e) {	//Transmit_as and Represent_as
					//transmit_as_and_represent_as_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					transmit_as_and_represent_as_type	= data[pos];
					analysis	+= "transmit_as_and_represent_as_type<1>:" + value;
					if(data[pos]==0x2d) {	//FC_TRANSMIT_AS
						analysis	+= " =>FC_TRANSMIT_AS(0x2d)\n";
					}else {	//FC_REPRESENT_AS
						analysis	+= " =>FC_REPRESENT_AS(0x2e)\n";
					}

					pos	+= 1;


					//flags<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					flags	= data[pos];
					analysis	+= "flags<1>:" + value;
					upper_4_bits	= (byte)(flags & 0xf0);
					lower_4_bits	= (byte)(flags & 0x0f);
					analysis	+= " =>";
					if(upper_4_bits==0x10) {	//PRESENTED_TYPE_IS_ARRAY
						analysis	+= "PRESENTED_TYPE_IS_ARRAY(0x10), ";
					}
					if(upper_4_bits==0x20) {	//PRESENTED_TYPE_ALIGN_4
						analysis	+= "PRESENTED_TYPE_ALIGN_4(0x20), ";
					}
					if(upper_4_bits==0x40) {	//PRESENTED_TYPE_ALIGN_8
						analysis	+= "PRESENTED_TYPE_ALIGN_8(0x40), ";
					}
					analysis	+= "alignment:" + lower_4_bits + "\n";

					pos	+= 1;


					//quintuple_index<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					quintuple_index	= getStringToInt(value, false);
					analysis	+= "quintuple_index<2>:" + value;
					analysis	+= " =>" + quintuple_index + "\n";

					pos	+= 2;


					//presented_type_memory_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					presented_type_memory_size	= getStringToInt(value, false);
					analysis	+= "presented_type_memory_size<2>:" + value;
					analysis	+= " =>" + presented_type_memory_size + "\n";

					pos	+= 2;


					//transmitted_type_buffer_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					transmitted_type_buffer_size	= getStringToInt(value, false);
					analysis	+= "transmitted_type_buffer_size<2>:" + value;
					if(transmitted_type_buffer_size==0) {
						analysis	+= " =>the size is varying\n";
					}else {
						analysis	+= " =>the actual fixed size:" + transmitted_type_buffer_size + "\n";
					}

					pos	+= 2;


					//transmitted_type_offset<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					transmitted_type_offset	= getStringToInt(value, false);
					analysis	+= "transmitted_type_offset<2>:" + value;
					off			= pos + transmitted_type_offset - basePos;
					analysis	+= " =>" + transmitted_type_offset + " =>TypeFormat[" + off + "]\n";

					if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
						offsetTable.add(off);
						ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
					}

					pos	+= 2;
				}else if(data[pos]==0xb4) {	//User-marshal
					//user_marshal_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					user_marshal_type	= data[pos];
					analysis	+= "user_marshal_type<1>:" + value;
					analysis	+= " =>FC_USER_MARSHAL(0xb4)\n";

					pos	+= 1;


					//flags<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					flags	= data[pos];
					analysis	+= "flags<1>:" + value;
					upper_4_bits	= (byte)(flags & 0xf0);
					lower_4_bits	= (byte)(flags & 0x0f);
					analysis	+= " =>";
					if((upper_4_bits&0xc0)==0x00) {	// no pointer
						analysis	+= "no pointer(0x00), ";
					}else if((upper_4_bits&0xc0)==0x40)	{	//USER_MARSHAL_REF
						analysis	+= "USER_MARSHAL_REF(0x40), ";
					}else if((upper_4_bits&0xc0)==0x80) {	//USER_MARSHAL_UNIQUE
						analysis	+= "USER_MARSHAL_UNIQUE(0x80), ";
					}else if((upper_4_bits&0xc0)==0xc0) {	//USER_MARSHAL_POINTER
						analysis	+= "USER_MARSHAL_POINTER(0xc0), ";
					}
					if((upper_4_bits&0x20)!= 0) {	//USER_MARSHAL_IID
						analysis	+= "USER_MARSHAL_IID(0x20), ";
					}
					analysis	+= "alignment:" + lower_4_bits + "\n";

					pos	+= 1;


					//quadruple_index<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					quadruple_index	= getStringToInt(value, false);
					analysis	+= "quadruple_index<2>:" + value;
					analysis	+= " =>" + quadruple_index + "\n";

					pos	+= 2;


					//user_type_memory_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					user_type_memory_size	= getStringToInt(value, false);
					analysis	+= "user_type_memory_size<2>:" + value;
					analysis	+= " =>" + user_type_memory_size + "\n";

					pos	+= 2;


					//transmitted_type_buffer_size<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					transmitted_type_buffer_size	= getStringToInt(value, false);
					analysis	+= "transmitted_type_buffer_size<2>:" + value;
					if(transmitted_type_buffer_size==0) {
						analysis	+= " =>the size is varying\n";
					}else {
						analysis	+= " =>the actual fixed size:" + transmitted_type_buffer_size + "\n";
					}

					pos	+= 2;


					//offset_to_the_transmitted_type<2>
					value	= "";
					for(int i=pos+2-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					offset_to_the_transmitted_type	= getStringToInt(value, false);
					analysis	+= "offset_to_the_transmitted_type<2>:" + value;
					off			= pos + offset_to_the_transmitted_type - basePos;
					analysis	+= " =>" + offset_to_the_transmitted_type + " =>TypeFormat[" + off + "]\n";

					if(offsetTable!=null && off>=0 && basePos+off<dataSize) {
						offsetTable.add(off);
						ret	= analyzeTypeFormatString(null, data, dataSize, basePos, basePos+off, transferSyntaxFlag, offsetTable);
					}

					pos	+= 2;
				}else if(data[pos]==0xb7) {	//Range
					//range_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					range_type	= data[pos];
					analysis	+= "range_type<1>:" + value;
					analysis	+= " =>FC_RANGE(0xb7)\n";

					pos	+= 1;


					//flags_type<1>
					value	= "";
					value	+= String.format("%02X", data[pos]).toUpperCase();
					flags_type	= data[pos];
					analysis	+= "flags_type<1>:" + value;
					upper_4_bits	= (byte)(flags_type & 0xf0);
					lower_4_bits	= (byte)(flags_type & 0x0f);
					analysis	+= "\n";

					pos	+= 1;


					//low_value<4>
					value	= "";
					for(int i=pos+4-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					low_value	= getStringToInt(value, false);
					analysis	+= "low_value<4>:" + value;
					analysis	+= " =>" + low_value + "\n";

					pos	+= 4;


					//high_value<4>
					value	= "";
					for(int i=pos+4-1; i>=pos; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					high_value	= getStringToInt(value, false);
					analysis	+= "high_value<4>:" + value;
					analysis	+= " =>" + high_value + "\n";

					pos	+= 4;
				}
			}
		}

		if(Format!=null) {
			Format.setAnalysis(Format.getAnalysis()+analysis);
		}

		return pos-startPos;
	}

	private void makeFormatInfoRef(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int dispatchTableCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2	= 0;


		if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//FormatInfoRef
			name		= "FormatInfoRef";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= ULONGLONG*dispatchTableCount;
			value		= "";
			analysis	= "";
			notes		= FormatInfoRefNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord FormatInfoRef				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FormatInfoRefItem 	= new TreeItem<>(FormatInfoRef);
//			FormatInfoRefItem.setExpanded(true);
			item.getChildren().add(FormatInfoRefItem);

			for(int j=0; j<dispatchTableCount; j++) {
				//0xXX	ULONGLONG FormatInfoRef
				name	= "FormatInfoRef["+j+"]";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= FormatInfoRefNotes;
				beforesize	= size;

				WinPE32TreeTableRecord FormatInfoRef_1					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FormatInfoRef_1Item	= new TreeItem<>(FormatInfoRef_1);
//				FormatInfoRef_1Item.setExpanded(true);
				FormatInfoRefItem.getChildren().add(FormatInfoRef_1Item);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
				if(pos2>0 && pos2+0x18<=dataSize) {
					//NDR64_PROC_FORMAT作成
					makeNDR64_PROC_FORMAT(FormatInfoRef_1Item, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
				}
			}
		}
	}

	private void makeNDR64_PROC_FORMAT(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {

		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		byte HandleType	= 0;
		byte ProcType	= 0;
		byte IsInterpreted	= 0;
		byte HandlesExceptions	= 0;
		byte Reserved	= 0;
		int numberOfParams	= 0;
		int extensionSize	= 0;
		int pos2	= 0;


		if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//NDR64_PROC_FORMAT
			name		= "NDR64_PROC_FORMAT";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x18;
			value		= "";
			analysis	= "";
			notes		= NDR64_PROC_FORMATNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord NDR64_PROC_FORMAT				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NDR64_PROC_FORMATItem 	= new TreeItem<>(NDR64_PROC_FORMAT);
//			NDR64_PROC_FORMATItem.setExpanded(true);
			item.getChildren().add(NDR64_PROC_FORMATItem);


			//0x00	NDR64_UINT32	Flags
			name	= "Flags";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			HandleType	= (byte)(v & 0x7);
			analysis	+= "HandleType(0x7):0x" + String.format("%02X", HandleType).toUpperCase() + "\n";
			ProcType	= (byte)((v & 0x38) >>> 3);
			analysis	+= "ProcType(0x38):0x" +  String.format("%02X", ProcType).toUpperCase() + "\n";
			if((v&0xc0)!=0) {
				IsInterpreted	= (byte)((v & 0xc0) >>> 6);
				analysis	+= "IsInterpreted(0xc0):0x" + String.format("%02X", IsInterpreted).toUpperCase() + "\n";
			}
			if((v&0x100)!=0) {
				analysis	+= "IsObject(0x100)\n";
			}
			if((v&0x200)!=0) {
				analysis	+= "IsAsync(0x200)\n";
			}
			if((v&0x400)!=0) {
				analysis	+= "IsEncode(0x400)\n";
			}
			if((v&0x800)!=0) {
				analysis	+= "IsDecode(0x800)\n";
			}
			if((v&0x1000)!=0) {
				analysis	+= "UsesFullPtrPackage(0x1000)\n";
			}
			if((v&0x2000)!=0) {
				analysis	+= "UsesRpcSmPackage(0x2000)\n";
			}
			if((v&0x4000)!=0) {
				analysis	+= "UsesPipes(0x4000)\n";
			}
			if((v&0x18000)!=0) {
				HandlesExceptions	= (byte)((v & 0x18000) >>> 15);
				analysis	+= "HandlesExceptions(0x18000):0x" + String.format("%02X", HandlesExceptions).toUpperCase() + "\n";
			}
			if((v&0x20000)!=0) {
				analysis	+= "ServerMustSize(0x20000)\n";
			}
			if((v&0x40000)!=0) {
				analysis	+= "ClientMustSize(0x40000)\n";
			}
			if((v&0x80000)!=0) {
				analysis	+= "HasReturn(0x80000)\n";
			}
			if((v&0x100000)!=0) {
				analysis	+= "HasComplexReturn(0x100000)\n";
			}
			if((v&0x200000)!=0) {
				analysis	+= "ServerHasCorrelation(0x200000)\n";
			}
			if((v&0x400000)!=0) {
				analysis	+= "ClientHasCorrelation(0x400000)\n";
			}
			if((v&0x800000)!=0) {
				analysis	+= "HasNotify(0x800000)\n";
			}
			if((v&0x1000000)!=0) {
				analysis	+= "HasOtherExtensions(0x1000000)\n";
			}
			if((v&0x2000000)!=0) {
				analysis	+= "HasBigByValueParam(0x2000000)\n";
			}
			if((v&0x4000000)!=0) {
				analysis	+= "HasArmParamLayout(0x4000000)\n";
			}
			if((v&0xf8000000)!=0) {
				Reserved	= (byte)((v & 0xf8000000) >>> 27);
				analysis	+= "Reserved(0xf8000000):0x" + String.format("%02X", Reserved).toUpperCase() + "\n";
			}

			notes		= NDR64_PROC_FORMAT_FlagsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Flags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FlagsItem	= new TreeItem<>(Flags);
//			FlagsItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(FlagsItem);


			//0x04	NDR64_UINT32	StackSize
			name	= "StackSize";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v + " bytes";
			notes		= NDR64_PROC_FORMAT_StackSizeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord StackSize					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> StackSizeItem	= new TreeItem<>(StackSize);
//			StackSizeItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(StackSizeItem);


			//0x08	NDR64_UINT32	ConstantClientBufferSize
			name	= "ConstantClientBufferSize";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v + " bytes";
			notes		= NDR64_PROC_FORMAT_ConstantClientBufferSizeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ConstantClientBufferSize					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ConstantClientBufferSizeItem	= new TreeItem<>(ConstantClientBufferSize);
//			ConstantClientBufferSizeItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(ConstantClientBufferSizeItem);


			//0x0c	NDR64_UINT32	ConstantServerBufferSize
			name	= "ConstantServerBufferSize";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v + " bytes";
			notes		= NDR64_PROC_FORMAT_ConstantServerBufferSizeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ConstantServerBufferSize					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ConstantServerBufferSizeItem	= new TreeItem<>(ConstantServerBufferSize);
//			ConstantServerBufferSizeItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(ConstantServerBufferSizeItem);


			//0x10	NDR64_UINT16	RpcFlags
			name	= "RpcFlags";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			if((v&0x1)!=0) {
				analysis	+= "Idempotent(0x1)\n";
			}
			if((v&0x2)!=0) {
				analysis	+= "Broadcast(0x2)\n";
			}
			if((v&0x4)!=0) {
				analysis	+= "Maybe(0x4)\n";
			}
			if((v&0x8)!=0) {
				analysis	+= "Reserved0(0x8)\n";
			}
			if((v&0x10)!=0) {
				analysis	+= "HasGuarantee(0x10)\n";
			}
			if((v&0xe0)!=0) {
				analysis	+= "Reserved1(0xe)\n";
			}
			if((v&0x100)!=0) {
				analysis	+= "Message(0x100)\n";
			}
			if((v&0x1e00)!=0) {
				analysis	+= "Reserved2(0x1e00)\n";
			}
			if((v&0x2000)!=0) {
				analysis	+= "InputSynchronous(0x2000)\n";
			}
			if((v&0x4000)!=0) {
				analysis	+= "Asynchronous(0x4000)\n";
			}
			if((v&0x8000)!=0) {
				analysis	+= "WinrtRemoteAsync(0x8000)\n";
			}
			notes		= NDR64_PROC_FORMAT_RpcFlagsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RpcFlags					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RpcFlagsItem	= new TreeItem<>(RpcFlags);
//			RpcFlagsItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(RpcFlagsItem);


			//0x12	NDR64_UINT16	FloatDoubleMask
			name	= "FloatDoubleMask";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			notes		= NDR64_PROC_FORMAT_FloatDoubleMaskNotes;
			beforesize	= size;

			WinPE32TreeTableRecord FloatDoubleMask					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FloatDoubleMaskItem	= new TreeItem<>(FloatDoubleMask);
//			FloatDoubleMaskItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(FloatDoubleMaskItem);


			//0x14	NDR64_UINT16	NumberOfParams
			name	= "NumberOfParams";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			numberOfParams	= v;
			analysis	= "";
			analysis	+= v;
			notes		= NDR64_PROC_FORMAT_NumberOfParamsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord NumberOfParams				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NumberOfParamsItem	= new TreeItem<>(NumberOfParams);
//			NumberOfParamsItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(NumberOfParamsItem);


			//0x16	NDR64_UINT16	ExtensionSize
			name	= "ExtensionSize";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			extensionSize	= v;
			analysis	= "";
			analysis	+= v + " bytes";
			notes		= NDR64_PROC_FORMAT_ExtensionSizeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ExtensionSize				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ExtensionSizeItem	= new TreeItem<>(ExtensionSize);
//			ExtensionSizeItem.setExpanded(true);
			NDR64_PROC_FORMATItem.getChildren().add(ExtensionSizeItem);
		}

		pos2	= pos + 0x18;

		if(extensionSize>0) {
			//NDR64_BIND_AND_NOTIFY_EXTENSION作成
			makeNdr64BindAndNotifyExtension(item, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
		}


		pos2	= pos + 0x18 + extensionSize;

		for(int k=0; k<numberOfParams; k++) {
			if(pos2>0 && pos2+0x10<=dataSize) {
				//NDR64_PARAM_FORMAT作成
				makeNDR64_PARAM_FORMAT(item, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, k);
			}

			pos2	+= 0x10;
		}
	}

	private void makeNdr64BindAndNotifyExtension(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {

		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用


		if(magicNumber.equals("020B")){	//PE32+
			//NDR64_BIND_AND_NOTIFY_EXTENSION
			name		= "NDR64_BIND_AND_NOTIFY_EXTENSION";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x8;
			value		= "";
			analysis	= "";
			notes		= NDR64_BIND_AND_NOTIFY_EXTENSIONNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord NDR64_BIND_AND_NOTIFY_EXTENSION					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NDR64_BIND_AND_NOTIFY_EXTENSIONItem	= new TreeItem<>(NDR64_BIND_AND_NOTIFY_EXTENSION);
//			NDR64_BIND_AND_NOTIFY_EXTENSIONItem.setExpanded(true);
			item.getChildren().add(NDR64_BIND_AND_NOTIFY_EXTENSIONItem);


			//0x00	NDR64_BIND_CONTEXT	Binding
			name	= "Binding";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x6;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= NDR64_BIND_AND_NOTIFY_EXTENSION_BindingNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Binding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> BindingItem	= new TreeItem<>(Binding);
//			BindingItem.setExpanded(true);
			NDR64_BIND_AND_NOTIFY_EXTENSIONItem.getChildren().add(BindingItem);

			//NDR64_BIND_CONTEXT作成
			makeNdr64BindContext(BindingItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos);


			//0x06	NDR64_UINT16	NotifyIndex
			name	= "NotifyIndex";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= NDR64_BIND_AND_NOTIFY_EXTENSION_NotifyIndexNotes;
			beforesize	= size;

			WinPE32TreeTableRecord NotifyIndex					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NotifyIndexItem	= new TreeItem<>(NotifyIndex);
//			NotifyIndexItem.setExpanded(true);
			NDR64_BIND_AND_NOTIFY_EXTENSIONItem.getChildren().add(NotifyIndexItem);
		}
	}

	private void makeNdr64BindContext(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {

		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用


		if(magicNumber.equals("020B")){	//PE32+
			//NDR64_BIND_CONTEXT
			name		= "NDR64_BIND_CONTEXT";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x6;
			value		= "";
			analysis	= "";
			notes		= NDR64_BIND_CONTEXTNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord NDR64_BIND_CONTEXT				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NDR64_BIND_CONTEXTItem	= new TreeItem<>(NDR64_BIND_CONTEXT);
//			NDR64_BIND_CONTEXTItem.setExpanded(true);
			item.getChildren().add(NDR64_BIND_CONTEXTItem);


			//0x00	NDR64_FORMAT_CHAR	HandleType
			name	= "HandleType";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= BYTE;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= data[offset];
			analysis	= "";
			analysis	+= "0x" + String.format("%02X", v).toUpperCase();
			notes		= NDR64_BIND_CONTEXT_HandleTypeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord HandleType				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> HandleTypeItem	= new TreeItem<>(HandleType);
//			HandleTypeItem.setExpanded(true);
			NDR64_BIND_CONTEXTItem.getChildren().add(HandleTypeItem);


			//0x01	NDR64_UINT8	Flags
			name	= "Flags";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= BYTE;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= data[offset];
			analysis	= "";
			notes		= NDR64_BIND_CONTEXT_FlagsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Flags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FlagsItem	= new TreeItem<>(Flags);
//			FlagsItem.setExpanded(true);
			NDR64_BIND_CONTEXTItem.getChildren().add(FlagsItem);


			//0x02	NDR64_UINT16	StackOffset
			name	= "StackOffset";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= NDR64_BIND_CONTEXT_StackOffsetNotes;
			beforesize	= size;

			WinPE32TreeTableRecord StackOffset					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> StackOffsetItem	= new TreeItem<>(StackOffset);
//			StackOffsetItem.setExpanded(true);
			NDR64_BIND_CONTEXTItem.getChildren().add(StackOffsetItem);


			//0x04	NDR64_UINT8	RoutineIndex
			name	= "RoutineIndex";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= BYTE;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= data[offset];
			analysis	= "";
			analysis	+= v;
			notes		= NDR64_BIND_CONTEXT_RoutineIndexNotes;
			beforesize	= size;

			WinPE32TreeTableRecord RoutineIndex					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RoutineIndexItem	= new TreeItem<>(RoutineIndex);
//			RoutineIndexItem.setExpanded(true);
			NDR64_BIND_CONTEXTItem.getChildren().add(RoutineIndexItem);


			//0x05	NDR64_UINT8	Ordinal
			name	= "Ordinal";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= BYTE;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= data[offset];
			analysis	= "";
			notes		= NDR64_BIND_CONTEXT_OrdinalNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Ordinal					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> OrdinalItem	= new TreeItem<>(Ordinal);
//			OrdinalItem.setExpanded(true);
			NDR64_BIND_CONTEXTItem.getChildren().add(OrdinalItem);
		}
	}

	private void makeNDR64_PARAM_FORMAT(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int index) {

		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2	= 0;
		byte reserved	= 0;


		if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//NDR64_PARAM_FORMAT
			name		= "NDR64_PARAM_FORMAT[" + index + "]";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x10;
			value		= "";
			analysis	= "";
			notes		= NDR64_PARAM_FORMATNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord NDR64_PARAM_FORMAT				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NDR64_PARAM_FORMATItem = new TreeItem<>(NDR64_PARAM_FORMAT);
//			NDR64_PARAM_FORMATItem.setExpanded(true);
			item.getChildren().add(NDR64_PARAM_FORMATItem);


			//0x00	PNDR64_FORMAT	Type
			name	= "Type";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			vl			= getStringToLong(value, false);
			analysis	= "";
			analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
			if(vl!=0 && vl-imageBaseAddress>0) {
				analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
			}
			notes		= NDR64_PARAM_FORMAT_TypeNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Type					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> TypeItem	= new TreeItem<>(Type);
//			TypeItem.setExpanded(true);
			NDR64_PARAM_FORMATItem.getChildren().add(TypeItem);


			//0x08	NDR64_PARAM_FLAGS	Attributes
			name	= "Attributes";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= getStringToInt(value, false);
			analysis	= "";
			if((v&0x1)!=0) {
				analysis	+= "MustSize(0x1)\n";
			}
			if((v&0x2)!=0) {
				analysis	+= "MustFree(0x2)\n";
			}
			if((v&0x4)!=0) {
				analysis	+= "IsPipe(0x4)\n";
			}
			if((v&0x8)!=0) {
				analysis	+= "IsIn(0x8)\n";
			}
			if((v&0x10)!=0) {
				analysis	+= "IsOut(0x10)\n";
			}
			if((v&0x20)!=0) {
				analysis	+= "IsReturn(0x20)\n";
			}
			if((v&0x40)!=0) {
				analysis	+= "IsBasetype(0x40)\n";
			}
			if((v&0x80)!=0) {
				analysis	+= "IsByValue(0x80)\n";
			}
			if((v&0x100)!=0) {
				analysis	+= "IsSimpleRef(0x100)\n";
			}
			if((v&0x200)!=0) {
				analysis	+= "IsDontCallFreeInst(0x200)\n";
			}
			if((v&0x400)!=0) {
				analysis	+= "SaveForAsyncFinish(0x400)\n";
			}
			if((v&0x800)!=0) {
				analysis	+= "IsPartialIgnore(0x800)\n";
			}
			if((v&0x1000)!=0) {
				analysis	+= "IsForceAllocate(0x1000)\n";
			}
			if((v&0x6000)!=0) {
				reserved	= (byte)((v & 0x6000) >>> 13);
				analysis	+= "Reserved(0x6000):0x"+ String.format("%02X", reserved).toUpperCase() +"\n";
			}
			if((v&0x8000)!=0) {
				analysis	+= "UseCache(0x8000)\n";
			}
			notes		= NDR64_PARAM_FORMAT_AttributesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Attributes				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> AttributesItem	= new TreeItem<>(Attributes);
//			AttributesItem.setExpanded(true);
			NDR64_PARAM_FORMATItem.getChildren().add(AttributesItem);


			//0x0a	NDR64_UINT16	Reserved
			name	= "Reserved";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= NDR64_PARAM_FORMAT_ReservedNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Reserved					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ReservedItem	= new TreeItem<>(Reserved);
//			ReservedItem.setExpanded(true);
			NDR64_PARAM_FORMATItem.getChildren().add(ReservedItem);


			//0x0c	NDR64_UINT32	StackOffset
			name	= "StackOffset";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v	= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= NDR64_PARAM_FORMAT_StackOffsetNotes;
			beforesize	= size;

			WinPE32TreeTableRecord StackOffset					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> StackOffsetItem	= new TreeItem<>(StackOffset);
//			StackOffsetItem.setExpanded(true);
			NDR64_PARAM_FORMATItem.getChildren().add(StackOffsetItem);
		}
	}

	private void makeMidlSyntaxInfo(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos, int midlSyntaxInfoCount) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2				= 0;
		int pos3				= 0;
		String tmpStr			= "";
		int transferSyntaxFlag	= 0;	// 0:unknown 1:NDR 2:NDR64
		int dispatchTableCount	= 0;
		ArrayList<Integer> procedureFormatStringOffsetTable	= null;
		ArrayList<Integer> typeFormatStringOffsetTable = null;


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			for(int j=0; j<midlSyntaxInfoCount; j++) {
				procedureFormatStringOffsetTable	= null;
				typeFormatStringOffsetTable = new ArrayList<>();
				typeFormatStringOffsetTable.add(0);
//				typeFormatStringOffsetTable.add(2);


				//MIDL_SYNTAX_INFO
				name		= "MIDL_SYNTAX_INFO[" + j + "]";
				rawAddr		= startSectionRawAddr + pos + 0x50*j;
				raw			= rawAddr;
				rva			= startSectionRVA + pos + 0x50*j;
				offset		= pos + 0x50*j;
				size		= 0x50;
				value		= "";
				analysis	= "";
				notes		= MIDL_SYNTAX_INFONotes;
				beforesize	= 0;

				WinPE32TreeTableRecord MIDL_SYNTAX_INFO					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> MIDL_SYNTAX_INFOItem 	= new TreeItem<>(MIDL_SYNTAX_INFO);
//				MIDL_SYNTAX_INFOItem.setExpanded(true);
				item.getChildren().add(MIDL_SYNTAX_INFOItem);


				//0x00	RPC_SYNTAX_IDENTIFIER	TransferSyntax
				name	= "TransferSyntax";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= 0x14;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				notes		= MIDL_SYNTAX_INFO_TransferSyntaxNotes;
				beforesize	= size;

				WinPE32TreeTableRecord TransferSyntax				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> TransferSyntaxItem	= new TreeItem<>(TransferSyntax);
//				TransferSyntaxItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(TransferSyntaxItem);

				pos2	= offset;
				tmpStr	= makeRpcSyntaxIdentifire(TransferSyntaxItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
				TransferSyntax.setAnalysis(tmpStr);

				if(tmpStr.contains("8A885D04-1CEB-11C9-9FE8-08002B104860")) {	// NDR
					transferSyntaxFlag	= 1;
				}else if(tmpStr.contains("71710533-BEBA-4937-8319-B5DBEF9CCC36")) {	// NDR64
					transferSyntaxFlag	= 2;
				}else {	// unknown
					transferSyntaxFlag	= 0;
				}

				MIDL_SYNTAX_INFO.setName(MIDL_SYNTAX_INFO.getName()+":"+tmpStr);


				//0x14	unsigned int	Padding
				name	= "Padding";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				notes		= MIDL_SYNTAX_INFO_PaddingNotes;
				beforesize	= size;

				WinPE32TreeTableRecord Padding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> PaddingItem	= new TreeItem<>(Padding);
//				PaddingItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(PaddingItem);


				//0x18	RPC_DISPATCH_TABLE *	DispatchTable
				name	= "DispatchTable";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SYNTAX_INFO_DispatchTableNotes;
				beforesize	= size;

				WinPE32TreeTableRecord DispatchTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DispatchTableItem	= new TreeItem<>(DispatchTable);
//				DispatchTableItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(DispatchTableItem);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
				if(pos2>0 && pos2+0x18<=dataSize) {
					//MIDL_STUB_DESC作成
					dispatchTableCount	= makeRpcDispatchTable(DispatchTableItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
				}


				//0x20	PFORMAT_STRING	ProcString
				name	= "ProcString";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SYNTAX_INFO_ProcStringNotes;
				beforesize	= size;

				WinPE32TreeTableRecord ProcString				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> ProcStringItem	= new TreeItem<>(ProcString);
//				ProcStringItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(ProcStringItem);

				pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;


				if(transferSyntaxFlag==0 || transferSyntaxFlag==1) {	//unknown or NDR
					//0x28	const unsigned short *	FmtStringOffset
					name	= "FmtStringOffset";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= ULONGLONG;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vl			= getStringToLong(value, false);
					analysis	= "";
					analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
					if(vl!=0 && vl-imageBaseAddress>0) {
						analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
					}
					notes		= MIDL_SYNTAX_INFO_FmtStringOffsetNotes;
					beforesize	= size;

					WinPE32TreeTableRecord FmtStringOffset					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> FmtStringOffsetItem	= new TreeItem<>(FmtStringOffset);
//					FmtStringOffsetItem.setExpanded(true);
					MIDL_SYNTAX_INFOItem.getChildren().add(FmtStringOffsetItem);

					pos3	= (int)(vl-imageBaseAddress)-startSectionRVA;
					if(pos3>0 && pos3<dataSize && transferSyntaxFlag==1) {
						//FmtStringOffsetTable作成
						procedureFormatStringOffsetTable	= makeFmtStringOffsetTable(FmtStringOffsetItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos3, dispatchTableCount);
					}

					if(pos2>0 && pos2<dataSize && procedureFormatStringOffsetTable!=null && transferSyntaxFlag==1) {
						//MIDL_PROC_FORMAT_STRING作成
						makeMidlProcFormatString(ProcStringItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, dispatchTableCount, procedureFormatStringOffsetTable, typeFormatStringOffsetTable, transferSyntaxFlag);
					}
				}else if(transferSyntaxFlag==2) {	//NDR64
					//0x28	ULONGLONG*	FormatInfoRef
					name	= "FormatInfoRef";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= ULONGLONG;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vl			= getStringToLong(value, false);
					analysis	= "";
					analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
					if(vl!=0 && vl-imageBaseAddress>0) {
						analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
					}
					notes		= MIDL_SYNTAX_INFO_FormatInfoRefNotes;
					beforesize	= size;

					WinPE32TreeTableRecord FormatInfoRef					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> FormatInfoRefItem	= new TreeItem<>(FormatInfoRef);
//					FormatInfoRefItem.setExpanded(true);
					MIDL_SYNTAX_INFOItem.getChildren().add(FormatInfoRefItem);

					pos3	= (int)(vl-imageBaseAddress)-startSectionRVA;
					if(pos3>0 && pos3<dataSize) {
						//FormatInfoRef作成
						makeFormatInfoRef(FormatInfoRefItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos3, dispatchTableCount);
					}
				}


				//0x30	PFORMAT_STRING	TypeString
				name	= "TypeString";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SYNTAX_INFO_TypeStringNotes;
				beforesize	= size;

				WinPE32TreeTableRecord TypeString				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> TypeStringItem	= new TreeItem<>(TypeString);
//				TypeStringItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(TypeStringItem);

				if(transferSyntaxFlag==1) {	//NDR
					pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
					if(pos2>0 && pos2<dataSize) {
						//MIDL_TYPE_FORMAT_STRING作成
						makeMidlTypeFormatString(TypeStringItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2, typeFormatStringOffsetTable, transferSyntaxFlag);
					}
				}


				//0x38	const void *	aUserMarshalQuadruple
				name	= "aUserMarshalQuadruple";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SYNTAX_INFO_aUserMarshalQuadrupleNotes;
				beforesize	= size;

				WinPE32TreeTableRecord aUserMarshalQuadruple				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> aUserMarshalQuadrupleItem	= new TreeItem<>(aUserMarshalQuadruple);
//				aUserMarshalQuadrupleItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(aUserMarshalQuadrupleItem);


				//0x40	const MIDL_INTERFACE_METHOD_PROPERTIES *	pMethodProperties
				name	= "pMethodProperties";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SYNTAX_INFO_pMethodPropertiesNotes;
				beforesize	= size;

				WinPE32TreeTableRecord pMethodProperties				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> pMethodPropertiesItem	= new TreeItem<>(pMethodProperties);
//				pMethodPropertiesItem.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(pMethodPropertiesItem);


				//0x48	ULONG_PTR	pReserved2
				name	= "pReserved2";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vl			= getStringToLong(value, false);
				analysis	= "";
				analysis	+= "0x" + String.format("%016X", vl).toUpperCase() + "\n";
				if(vl!=0 && vl-imageBaseAddress>0) {
					analysis	+= "=>RVA=0x" + String.format("%016X", vl-imageBaseAddress).toUpperCase();
				}
				notes		= MIDL_SYNTAX_INFO_pReserved2Notes;
				beforesize	= size;

				WinPE32TreeTableRecord pReserved2				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> pReserved2Item	= new TreeItem<>(pReserved2);
//				pReserved2Item.setExpanded(true);
				MIDL_SYNTAX_INFOItem.getChildren().add(pReserved2Item);
			}
		}
	}

	private void makeMidlMethodProperty(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2				= 0;
		String tmpStr			= "";


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//MIDL_METHOD_PROPERTY
			name		= "MIDL_METHOD_PROPERTY";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x10;
			value		= "";
			analysis	= "";
			notes		= MIDL_METHOD_PROPERTYNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_METHOD_PROPERTY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_METHOD_PROPERTYItem 	= new TreeItem<>(MIDL_METHOD_PROPERTY);
//			MIDL_METHOD_PROPERTYItem.setExpanded(true);
			item.getChildren().add(MIDL_METHOD_PROPERTYItem);


			//0x00	unsigned long	Id
			name	= "Id";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= MIDL_METHOD_PROPERTY_IdNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Id				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> IdItem	= new TreeItem<>(Id);
//			IdItem.setExpanded(true);
			MIDL_METHOD_PROPERTYItem.getChildren().add(IdItem);


			//0x04	unsigned int	Padding
			name	= "Padding";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x6;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= MIDL_METHOD_PROPERTY_PaddingNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PaddingItem	= new TreeItem<>(Padding);
//			PaddingItem.setExpanded(true);
			MIDL_METHOD_PROPERTYItem.getChildren().add(PaddingItem);


			//0x08	ULONG_PTR	Value
			name	= "Value";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= MIDL_METHOD_PROPERTY_ValueNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Value					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ValueItem	= new TreeItem<>(Value);
//			ValueItem.setExpanded(true);
			MIDL_METHOD_PROPERTYItem.getChildren().add(ValueItem);
		}
	}

	private void makeMidlMethodPropertyMap(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2				= 0;
		String tmpStr			= "";


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//MIDL_METHOD_PROPERTY_MAP
			name		= "MIDL_METHOD_PROPERTY_MAP";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x10;
			value		= "";
			analysis	= "";
			notes		= MIDL_METHOD_PROPERTY_MAPNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_METHOD_PROPERTY_MAP					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_METHOD_PROPERTY_MAPItem 	= new TreeItem<>(MIDL_METHOD_PROPERTY_MAP);
//			MIDL_METHOD_PROPERTY_MAPItem.setExpanded(true);
			item.getChildren().add(MIDL_METHOD_PROPERTY_MAPItem);


			//0x00	unsigned long	Count
			name	= "Count";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= MIDL_METHOD_PROPERTY_MAP_CountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Count			= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> CountItem	= new TreeItem<>(Count);
//			CountItem.setExpanded(true);
			MIDL_METHOD_PROPERTY_MAPItem.getChildren().add(CountItem);


			//0x04	unsigned int	Padding
			name	= "Padding";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= MIDL_METHOD_PROPERTY_MAP_PaddingNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PaddingItem	= new TreeItem<>(Padding);
//			PaddingItem.setExpanded(true);
			MIDL_METHOD_PROPERTY_MAPItem.getChildren().add(PaddingItem);


			//0x08	const MIDL_METHOD_PROPERTY *	Properties
			name	= "Properties";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= MIDL_METHOD_PROPERTY_MAP_PropertiesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Properties				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PropertiesItem	= new TreeItem<>(Properties);
//			PropertiesItem.setExpanded(true);
			MIDL_METHOD_PROPERTY_MAPItem.getChildren().add(PropertiesItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x16<=dataSize) {
				//MIDL_METHOD_PROPERTY_MAP作成
				makeMidlMethodProperty(MIDL_METHOD_PROPERTY_MAPItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			}
		}
	}

	private void makeMidlInterfaceMethodProperties(TreeItem<WinPE32TreeTableRecord> item, int sectionVirtualSize, String sectionVirtualAddress, int sectionSizeOfRawData, String sectionPointerToRawData, int pos) {
		//開始アドレス取得
		int startSectionRawAddr		= getStringToInt(sectionPointerToRawData, false);
		int startSectionRVA			= getStringToInt(sectionVirtualAddress, false);

		//データ取得用変数
		int dataSize	= sectionSizeOfRawData;
		byte[] data		= getBintableBytes(startSectionRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//保存用
		int pos2				= 0;
		String tmpStr			= "";


		if(magicNumber.equals("010B")) {	//PE32


		}else if(magicNumber.equals("020B")){	//PE32+
			long imageBaseAddress	= getStringToLong(imageBaseAddrStr, false);

			//MIDL_INTERFACE_METHOD_PROPERTIES
			name		= "MIDL_INTERFACE_METHOD_PROPERTIES";
			rawAddr		= startSectionRawAddr + pos;
			raw			= rawAddr;
			rva			= startSectionRVA + pos;
			offset		= pos;
			size		= 0x10;
			value		= "";
			analysis	= "";
			notes		= MIDL_INTERFACE_METHOD_PROPERTIESNotes;
			beforesize	= 0;

			WinPE32TreeTableRecord MIDL_INTERFACE_METHOD_PROPERTIES					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MIDL_INTERFACE_METHOD_PROPERTIESItem 	= new TreeItem<>(MIDL_INTERFACE_METHOD_PROPERTIES);
//			MIDL_INTERFACE_METHOD_PROPERTIESItem.setExpanded(true);
			item.getChildren().add(MIDL_INTERFACE_METHOD_PROPERTIESItem);


			//0x00	unsigned short	MethodCount
			name	= "MethodCount";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= USHORT;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= v;
			notes		= MIDL_INTERFACE_METHOD_PROPERTIES_MethodCountNotes;
			beforesize	= size;

			WinPE32TreeTableRecord MethodCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MethodCountItem	= new TreeItem<>(MethodCount);
//			MethodCountItem.setExpanded(true);
			MIDL_INTERFACE_METHOD_PROPERTIESItem.getChildren().add(MethodCountItem);


			//0x02	0x6	Padding
			name	= "Padding";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= 0x6;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= MIDL_INTERFACE_METHOD_PROPERTIES_PaddingNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Padding					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PaddingItem	= new TreeItem<>(Padding);
//			PaddingItem.setExpanded(true);
			MIDL_INTERFACE_METHOD_PROPERTIESItem.getChildren().add(PaddingItem);


			//0x08	const MIDL_METHOD_PROPERTY_MAP * const *	MethodProperties
			name	= "MethodProperties";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONGLONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= MIDL_INTERFACE_METHOD_PROPERTIES_MethodPropertiesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord MethodProperties					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> MethodPropertiesItem	= new TreeItem<>(MethodProperties);
//			MethodPropertiesItem.setExpanded(true);
			MIDL_INTERFACE_METHOD_PROPERTIESItem.getChildren().add(MethodPropertiesItem);

			pos2	= (int)(vl-imageBaseAddress)-startSectionRVA;
			if(pos2>0 && pos2+0x16<=dataSize) {
				//MIDL_METHOD_PROPERTY_MAP作成
				makeMidlMethodPropertyMap(MethodPropertiesItem, sectionVirtualSize, sectionVirtualAddress, sectionSizeOfRawData, sectionPointerToRawData, pos2);
			}
		}
	}

	private void makeImageExportDirectory(TreeItem<WinPE32TreeTableRecord> item){

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_EXPORT_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_EXPORT_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;


		//各テーブル
		int numFunctions	= 0;
		int numNames		= 0;
		int ordinalBase		= 0;
		TreeItem<WinPE32TreeTableRecord> EXPORT_ADDRESS_TABLEItem		= null;
		TreeItem<WinPE32TreeTableRecord> EXPORT_NAME_POINTER_TABLEItem	= null;
		TreeItem<WinPE32TreeTableRecord> EXPORT_ORDINAL_TABLEItem		= null;

		String strTmp	= "";
		int raw_v		= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_EXPORT_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_EXPORT_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_EXPORT_RVA, IMAGE_DIRECTORY_ENTRY_EXPORT_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_EXPORT_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;


					//IMAGE_EXPORT_DIRECTORY
					name		= "IMAGE_EXPORT_DIRECTORY";
					rawAddr		+= beforesize;
					raw			= rawAddr;
					offset		+= beforesize;
					rva			= startSectionRVA + offset;
					size		= IMAGE_EXPORT_DIRECTORY_SIZE;
					value		= "";
					analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
					notes		= IMAGE_EXPORT_DIRECTORYNotes;
					beforesize	= 0;
					baseOffset	= offset;

					WinPE32TreeTableRecord IMAGE_EXPORT_DIRECTORY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> IMAGE_EXPORT_DIRECTORYItem 	= new TreeItem<>(IMAGE_EXPORT_DIRECTORY);
//					IMAGE_EXPORT_DIRECTORYItem.setExpanded(true);
					item.getChildren().add(IMAGE_EXPORT_DIRECTORYItem);


					//0x00	DWORD	Characteristics
					name	= "Characteristics";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					notes		= IMAGE_EXPORT_DIRECTORYCharacteristicsNotes;
					beforesize	= size;

					WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//					CharacteristicsItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(CharacteristicsItem);


					//0x04	DWORD	TimeDateStamp
					name	= "TimeDateStamp";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					Date date 	= new Date(Long.parseLong(value, 16)*1000);
					analysis	= date.toString();
					notes		= IMAGE_EXPORT_DIRECTORYTimeDateStampNotes;
					beforesize	= size;

					WinPE32TreeTableRecord TimeDateStamp					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> TimeDateStampItem	= new TreeItem<>(TimeDateStamp);
//					TimeDateStampItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(TimeDateStampItem);


					//0x08	WORD	MajorVersion
					name	= "MajorVersion";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= WORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					notes		= IMAGE_EXPORT_DIRECTORYMajorVersionNotes;
					beforesize	= size;

					WinPE32TreeTableRecord MajorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> MajorVersionItem	= new TreeItem<>(MajorVersion);
//					MajorVersionItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(MajorVersionItem);


					//0x0a	WORD	MinorVersion
					name	= "MinorVersion";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= WORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					notes		= IMAGE_EXPORT_DIRECTORYMinorVersionNotes;
					beforesize	= size;

					WinPE32TreeTableRecord MinorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> MinorVersionItem	= new TreeItem<>(MinorVersion);
//					MinorVersionItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(MinorVersionItem);


					//0x0c	DWORD	Name
					name	= "Name";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v	= getStringToInt(value, false);
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMAGE_EXPORT_DIRECTORYNameNotes;
					beforesize	= size;

					WinPE32TreeTableRecord Name					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> NameItem	= new TreeItem<>(Name);
//					NameItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(NameItem);

					//Name作成
					makeImageExportDirectoryName(NameItem, IMAGE_EXPORT_DIRECTORY, value, strTmp);

					strTmp	= "";
					raw_v	= 0;


					//0x10	DWORD	Base
					name	= "Base";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v	= getStringToInt(value, false);
					analysis	= "OrdinalBase="+v;
					notes		= IMAGE_EXPORT_DIRECTORYBaseNotes;
					beforesize	= size;
					ordinalBase	= v;

					WinPE32TreeTableRecord Base					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> BaseItem	= new TreeItem<>(Base);
//					BaseItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(BaseItem);


					//0x14	DWORD	NumberOfFunctions
					name	= "NumberOfFunctions";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v			= getStringToInt(value, false);
					analysis	= String.valueOf(v);
					notes		= IMAGE_EXPORT_DIRECTORYNumberOfFunctionsNotes;
					beforesize	= size;
					numFunctions	= v;

					WinPE32TreeTableRecord NumberOfFunctions					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> NumberOfFunctionsItem		= new TreeItem<>(NumberOfFunctions);
//					NumberOfFunctionsItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(NumberOfFunctionsItem);


					//0x18	DWORD	NumberOfNames
					name	= "NumberOfNames";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v			= getStringToInt(value, false);
					analysis	= String.valueOf(v);
					notes		= IMAGE_EXPORT_DIRECTORYNumberOfNamesNotes;
					beforesize	= size;
					numNames	= v;

					WinPE32TreeTableRecord NumberOfNames				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> NumberOfNamesItem	= new TreeItem<>(NumberOfNames);
//					NumberOfNamesItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(NumberOfNamesItem);


					//0x1c	DWORD	AddressOfFunctions
					name	= "AddressOfFunctions";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v	= getStringToInt(value, false);
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMAGE_EXPORT_DIRECTORYAddressOfFunctionsNotes;
					beforesize	= size;

					WinPE32TreeTableRecord AddressOfFunctions					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> AddressOfFunctionsItem		= new TreeItem<>(AddressOfFunctions);
//					AddressOfFunctionsItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(AddressOfFunctionsItem);

					//EXPORT_ADDRESS_TABLE作成
					EXPORT_ADDRESS_TABLEItem	= makeExportAddressTable(AddressOfFunctionsItem, value, strTmp, numFunctions);

					strTmp	= "";
					raw_v	= 0;


					//0x20	DWORD	AddressOfNames
					name	= "AddressOfNames";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v	= getStringToInt(value, false);
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMAGE_EXPORT_DIRECTORYAddressOfNamesNotes;
					beforesize	= size;

					WinPE32TreeTableRecord AddressOfNames				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> AddressOfNamesItem	= new TreeItem<>(AddressOfNames);
//					AddressOfNamesItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(AddressOfNamesItem);

					//EXPORT_NAME_POINTER_TABLE作成
					EXPORT_NAME_POINTER_TABLEItem = makeExportNamePointerTable(AddressOfNamesItem, value, strTmp, numNames);

					strTmp	= "";
					raw_v	= 0;


					//0x24	DWORD	AddressOfNameOrdinals
					name	= "AddressOfNameOrdinals";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					offset	+= beforesize;
					rva		= startSectionRVA + offset;
					size	= DWORD;
					value	= "";
					for(int i=offset+size-1; i>=offset; i-- ){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					analysis	= "";
					v	= getStringToInt(value, false);
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMAGE_EXPORT_DIRECTORYAddressOfNameOrdinalsNotes;
					beforesize	= size;

					WinPE32TreeTableRecord AddressOfNameOrdinals				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> AddressOfNameOrdinalsItem	= new TreeItem<>(AddressOfNameOrdinals);
//					AddressOfNameOrdinalsItem.setExpanded(true);
					IMAGE_EXPORT_DIRECTORYItem.getChildren().add(AddressOfNameOrdinalsItem);

					//EXPORT_ORDINAL_TABLE作成
					EXPORT_ORDINAL_TABLEItem = makeExportOrdinalTable(AddressOfNameOrdinalsItem, value, strTmp, numNames);

					strTmp	= "";
					raw_v	= 0;


					//EXPORT_SYMBOL作成
					makeExportSymbol(ordinalBase, EXPORT_ADDRESS_TABLEItem, numFunctions, EXPORT_NAME_POINTER_TABLEItem, numNames, EXPORT_ORDINAL_TABLEItem);


				}
			}
		}
	}

	private void makeImageExportDirectoryName(TreeItem<WinPE32TreeTableRecord> item,
											  WinPE32TreeTableRecord record,
											  String strRVAAddr,
											  String strRawAddr){
		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int offset		= 0;
		int rva			= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		int addr		= 0;

		//0x00	BYTE	NAME[1];
		name		= "Name";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		offset		+= beforesize;
		rva			= startRVA + offset;
		size		= 0;
		value		= "";
		analysis	= "";
		addr		= raw;
		do{
			//データ取得
			dataSize	= BYTE;
			data		= getBintableBytes(addr, dataSize);
			value		+= String.format("%02X", data[0]).toUpperCase();
			analysis	+= String.format("%c", data[0]);
			addr++;
			size++;
		}while(data[0] != 0);
		notes		= "";
		beforesize	= size;
		v			= 0;

		WinPE32TreeTableRecord Name					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> NameItem	= new TreeItem<>(Name);
//		NameItem.setExpanded(true);
		item.getChildren().add(NameItem);

		record.setName(record.getName()+":"+analysis);

	}


	private TreeItem<WinPE32TreeTableRecord> makeExportAddressTable(TreeItem<WinPE32TreeTableRecord> item,
																	String strRVAAddr,
																	String strRawAddr,
																	int numberOfFunctions) {

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		//データ取得
		dataSize		= DWORD*numberOfFunctions;
		data			= getBintableBytes(startRawAddr, dataSize);


		//EXPORT_ADDRESS_TABLE
		name		= "EXPORT_ADDRESS_TABLE";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		offset		= 0x0;
		rva			= startRVA;
		size		= DWORD*numberOfFunctions;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= EXPORT_ADDRESS_TABLENotes;
		beforesize	= 0;
		v			= 0;

		WinPE32TreeTableRecord EXPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> EXPORT_ADDRESS_TABLEItem 	= new TreeItem<>(EXPORT_ADDRESS_TABLE);
//		EXPORT_ADDRESS_TABLEItem.setExpanded(true);
		item.getChildren().add(EXPORT_ADDRESS_TABLEItem);


		for(int c=0; c<numberOfFunctions; c++){

			//0x00	DWORD	AddressOfFunction
			name	= "AddressOfFunction"+"["+c+"]";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		= startRVA + offset;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= EXPORT_ADDRESS_TABLEAddressOfFunctionNotes;
			beforesize	= size;

			WinPE32TreeTableRecord AddressOfFunction				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> AddressOfFunctionItem	= new TreeItem<>(AddressOfFunction);
//			AddressOfFunctionItem.setExpanded(true);
			EXPORT_ADDRESS_TABLEItem.getChildren().add(AddressOfFunctionItem);

		}

		return EXPORT_ADDRESS_TABLEItem;
	}

	private TreeItem<WinPE32TreeTableRecord> makeExportNamePointerTable(TreeItem<WinPE32TreeTableRecord> item,
																		String strRVAAddr,
																		String strRawAddr,
																		int numberOfNames) {
		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//データ取得
		dataSize		= DWORD*numberOfNames;
		data			= getBintableBytes(startRawAddr, dataSize);

		String strTmp	= "";
		int raw_v		= 0;


		//EXPORT_NAME_POINTER_TABLE
		name		= "EXPORT_NAME_POINTER_TABLE";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		offset		= 0x0;
		rva			= startRVA;
		size		= DWORD*numberOfNames;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= EXPORT_NAME_POINTER_TABLENotes;
		beforesize	= 0;
		v			= 0;

		WinPE32TreeTableRecord EXPORT_NAME_POINTER_TABLE				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> EXPORT_NAME_POINTER_TABLEItem 	= new TreeItem<>(EXPORT_NAME_POINTER_TABLE);
//		EXPORT_NAME_POINTER_TABLEItem.setExpanded(true);
		item.getChildren().add(EXPORT_NAME_POINTER_TABLEItem);


		for(int c=0; c<numberOfNames; c++){

			//0x00	DWORD	AddressOfNames
			name	= "AddressOfNames"+"["+c+"]";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		= startRVA + offset;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v	= getStringToInt(value, false);
			if(v != 0){
				strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
				raw_v		= getStringToInt(strTmp, false);
				analysis	= "Raw=0x" + strTmp;
			}
			notes		= EXPORT_NAME_POINTER_TABLEAddressOfNamesNotes;
			beforesize	= size;

			WinPE32TreeTableRecord AddressOfNames				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> AddressOfNamesItem	= new TreeItem<>(AddressOfNames);
//			AddressOfNamesItem.setExpanded(true);
			EXPORT_NAME_POINTER_TABLEItem.getChildren().add(AddressOfNamesItem);

			//Name作成
			makeImageExportDirectoryName(AddressOfNamesItem, AddressOfNames, value, strTmp);

			strTmp	= "";
			raw_v	= 0;

		}

		return EXPORT_NAME_POINTER_TABLEItem;
	}

	private TreeItem<WinPE32TreeTableRecord> makeExportOrdinalTable(TreeItem<WinPE32TreeTableRecord> item,
									 								String strRVAAddr,
									 								String strRawAddr,
									 								int numberOfNames) {
		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		//データ取得
		dataSize		= WORD*numberOfNames;
		data			= getBintableBytes(startRawAddr, dataSize);


		//EXPORT_ORDINAL_TABLE
		name		= "EXPORT_ORDINAL_TABLE";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		offset		= 0x0;
		rva			= startRVA;
		size		= WORD*numberOfNames;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= EXPORT_ORDINAL_TABLENotes;
		beforesize	= 0;
		v			= 0;

		WinPE32TreeTableRecord EXPORT_ORDINAL_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> EXPORT_ORDINAL_TABLEItem 	= new TreeItem<>(EXPORT_ORDINAL_TABLE);
//		EXPORT_ORDINAL_TABLEItem.setExpanded(true);
		item.getChildren().add(EXPORT_ORDINAL_TABLEItem);


		for(int c=0; c<numberOfNames; c++){

			//0x00	WORD	Ordinals
			name	= "Ordinals"+"["+c+"]";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		= startRVA + offset;
			size	= WORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			analysis	= Integer.toString(v);
			notes		= EXPORT_ORDINAL_TABLEOrdinalsNotes;
			beforesize	= size;

			WinPE32TreeTableRecord Ordinals				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> OrdinalsItem	= new TreeItem<>(Ordinals);
//			OrdinalsItem.setExpanded(true);
			EXPORT_ORDINAL_TABLEItem.getChildren().add(OrdinalsItem);

		}

		return EXPORT_ORDINAL_TABLEItem;
	}

	private void makeExportSymbol(int ordinalBase,
								  TreeItem<WinPE32TreeTableRecord> EXPORT_ADDRESS_TABLEItem,
								  int numFunctions,
								  TreeItem<WinPE32TreeTableRecord> EXPORT_NAME_POINTER_TABLEItem,
								  int numNames,
								  TreeItem<WinPE32TreeTableRecord> EXPORT_ORDINAL_TABLEItem) {

		ObservableList<TreeItem<WinPE32TreeTableRecord>> EXPORT_ADDRESS_TABLEItem_list	= EXPORT_ADDRESS_TABLEItem.getChildren();
		Iterator<TreeItem<WinPE32TreeTableRecord>> EXPORT_ADDRESS_TABLEItem_iterator	= EXPORT_ADDRESS_TABLEItem_list.iterator();
		TreeItem<WinPE32TreeTableRecord> AddressOfFunctionItem							= null;
		WinPE32TreeTableRecord AddressOfFunctionRecord									= null;

		ObservableList<TreeItem<WinPE32TreeTableRecord>> EXPORT_NAME_POINTER_TABLEItem_list = EXPORT_NAME_POINTER_TABLEItem.getChildren();

		ObservableList<TreeItem<WinPE32TreeTableRecord>> EXPORT_ORDINAL_TABLEItem_list = EXPORT_ORDINAL_TABLEItem.getChildren();


		//設定用変数
		String name		= "";
		String value	= "";
		String analysis	= "";
		String notes	= "";

		//
		int addressRecordIndex	= 0;
		int symbolRVA			= 0;


		while(EXPORT_ADDRESS_TABLEItem_iterator.hasNext()){
			AddressOfFunctionItem		= (TreeItem<WinPE32TreeTableRecord>)EXPORT_ADDRESS_TABLEItem_iterator.next();
			AddressOfFunctionRecord		= AddressOfFunctionItem.getValue();

			//ExportSymbolRVA
			name		= "ExportSymbolRVA";
			value		= "";
			analysis	= "";
			notes		= EXPORT_ADDRESS_TABLEExportSymbolRVANotes;

			//エクスポートシンボルのRVA取得
			symbolRVA	= getStringToInt(AddressOfFunctionRecord.getValue(), false);

			WinPE32TreeTableRecord ExportSymbolRVA					= new WinPE32TreeTableRecord(name, AddressOfFunctionRecord.getRaw(), AddressOfFunctionRecord.getRVA(), AddressOfFunctionRecord.getOffset(), AddressOfFunctionRecord.getSize(), AddressOfFunctionRecord.getValue(), AddressOfFunctionRecord.getAnalysis(), notes);
			TreeItem<WinPE32TreeTableRecord> ExportSymbolRVAItem	= new TreeItem<>(ExportSymbolRVA);
//			ExportSymbolRVAItem.setExpanded(true);
			AddressOfFunctionItem.getChildren().add(ExportSymbolRVAItem);


			//Ordinal
			int ordinal				= ordinalBase;
			int ordinalRecordIntex	= 0;

			name		= "Ordinal";
			analysis	= "";
			notes		= EXPORT_ADDRESS_TABLEOrdinalNotes;

			Iterator<TreeItem<WinPE32TreeTableRecord>> EXPORT_ORDINAL_TABLEItem_iterator	= EXPORT_ORDINAL_TABLEItem_list.iterator();
			TreeItem<WinPE32TreeTableRecord> OrdinalsItem									= null;
			WinPE32TreeTableRecord OrdinalRecord											= null;

			while(EXPORT_ORDINAL_TABLEItem_iterator.hasNext()){
				OrdinalsItem		= (TreeItem<WinPE32TreeTableRecord>)EXPORT_ORDINAL_TABLEItem_iterator.next();
				OrdinalRecord		= OrdinalsItem.getValue();
				int ov				= getStringToInt(OrdinalRecord.getValue(), false);

				if(addressRecordIndex==ov){

					ordinal		+= ov;
					analysis	= "AddressOfFunctionIndex="+OrdinalRecord.getName()+"="+ov+"\n";
					analysis	+= "Ordinal=OrdinalBase+"+OrdinalRecord.getName()+"="+ordinal;

					WinPE32TreeTableRecord Ordinal					= new WinPE32TreeTableRecord(name, "", "", "", "", Integer.toString(ordinal), analysis, notes);
					TreeItem<WinPE32TreeTableRecord> OrdinalItem	= new TreeItem<>(Ordinal);
//					OrdinalItem.setExpanded(true);
					AddressOfFunctionItem.getChildren().add(OrdinalItem);

					//Ordinal[ordinalRecordIntex]
					OrdinalItem.getChildren().add(OrdinalsItem);

					break;

				}

				ordinalRecordIntex++;
			}

			if(ordinalRecordIntex>=EXPORT_ORDINAL_TABLEItem_list.size()){
				WinPE32TreeTableRecord Ordinal					= new WinPE32TreeTableRecord(name, "", "", "", "", "", analysis, notes);
				TreeItem<WinPE32TreeTableRecord> OrdinalItem	= new TreeItem<>(Ordinal);
//				OrdinalItem.setExpanded(true);
				AddressOfFunctionItem.getChildren().add(OrdinalItem);

				ordinalRecordIntex=-1;
			}


			//ExportSymbolName
			name		= "ExportSymbolName";
			analysis	= "";
			notes		= EXPORT_ADDRESS_TABLEExportSymbolNameNotes;

			String symbolname	= "";

			if(ordinalRecordIntex!=-1){
				TreeItem<WinPE32TreeTableRecord> AddressOfNamesItem		= EXPORT_NAME_POINTER_TABLEItem_list.get(ordinalRecordIntex);
				WinPE32TreeTableRecord AddressOfNamesRecord				= AddressOfNamesItem.getValue();

				analysis	= AddressOfNamesRecord.getName();
				symbolname	= AddressOfNamesItem.getChildren().get(0).getValue().getAnalysis();

				WinPE32TreeTableRecord ExportSymbolName					= new WinPE32TreeTableRecord(name, AddressOfNamesRecord.getRaw(), AddressOfNamesRecord.getRVA(), AddressOfNamesRecord.getOffset(), AddressOfNamesRecord.getSize(), AddressOfNamesRecord.getValue(), analysis, notes);
				TreeItem<WinPE32TreeTableRecord> ExportSymbolNameItem	= new TreeItem<>(ExportSymbolName);
//				ExportSymbolNameItem.setExpanded(true);
				AddressOfFunctionItem.getChildren().add(ExportSymbolNameItem);

				//AddressOfNames[ordinalRecordIntex]
				ExportSymbolNameItem.getChildren().add(AddressOfNamesItem.getChildren().get(0));

			}else{
				WinPE32TreeTableRecord ExportSymbolName					= new WinPE32TreeTableRecord(name, "", "", "", "", "", analysis, notes);
				TreeItem<WinPE32TreeTableRecord> ExportSymbolNameItem	= new TreeItem<>(ExportSymbolName);
//				ExportSymbolNameItem.setExpanded(true);
				AddressOfFunctionItem.getChildren().add(ExportSymbolNameItem);

			}


			//ForwardedTo
			name		= "ForwardedTo";
			analysis	= "";
			notes		= EXPORT_ADDRESS_TABLEForwardedToNotes;

			if(symbolRVA>=getStringToInt(IMAGE_DIRECTORY_ENTRY_EXPORT_RVA, false) && symbolRVA<=getStringToInt(IMAGE_DIRECTORY_ENTRY_EXPORT_RVA, false)+IMAGE_DIRECTORY_ENTRY_EXPORT_RVA_SIZE){
				analysis	= "True";

			}else{
				analysis	= "false";

			}
			WinPE32TreeTableRecord ForwardedTo					= new WinPE32TreeTableRecord(name, "", "", "", "", "", analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ForwardedToItem	= new TreeItem<>(ForwardedTo);
//			ForwardedToItem.setExpanded(true);
			AddressOfFunctionItem.getChildren().add(ForwardedToItem);

			if(ordinal>=ordinalBase){
				AddressOfFunctionRecord.setName(AddressOfFunctionRecord.getName()+":"+"Ordinal="+ordinal+", "+symbolname);
			}

			addressRecordIndex++;

		}
	}

	private void makeImageImportDescriptor(TreeItem<WinPE32TreeTableRecord> item){

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_IMPORT_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_IMPORT_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//カウント
		int count		= 0;
		int iatCount	= 0;

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		String strTmp	= "";
		int raw_v	= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_IMPORT_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_IMPORT_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_IMPORT_RVA, IMAGE_DIRECTORY_ENTRY_IMPORT_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_IMPORT_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;

					do{
						//IMAGE_IMPORT_DESCRIPTOR
						name	= "IMAGE_IMPORT_DESCRIPTOR"+"["+count+"]";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= IMAGE_IMPORT_DESCRIPTOR_SIZE;
						value	= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_IMPORT_DESCRIPTORNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_IMPORT_DESCRIPTOR					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_IMPORT_DESCRIPTORItem 	= new TreeItem<>(IMAGE_IMPORT_DESCRIPTOR);
//						IMAGE_IMPORT_DESCRIPTORItem.setExpanded(true);
						item.getChildren().add(IMAGE_IMPORT_DESCRIPTORItem);


						//0x00	PIMAGE_THUNK_DATA	OriginalFirstThunk
						name	= "OriginalFirstThunk";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= PIMAGE_THUNK_DATA_SIZE;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_IMPORT_DESCRIPTOROriginalFirstThunkNotes;
						beforesize	= size;

						WinPE32TreeTableRecord OriginalFirstThunk				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> OriginalFirstThunkItem	= new TreeItem<>(OriginalFirstThunk);
//						OriginalFirstThunkItem.setExpanded(true);
						IMAGE_IMPORT_DESCRIPTORItem.getChildren().add(OriginalFirstThunkItem);

						//IMPORT_NAME_TABLE作成
						if(!value.equals("00000000")){
							makeImportNameTable(OriginalFirstThunkItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x04	DWORD	TimeDateStamp
						name	= "TimeDateStamp";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						Date date 	= new Date(Long.parseLong(value, 16)*1000);
						analysis	= date.toString();
						notes		= IMAGE_IMPORT_DESCRIPTORTimeDateStampNotes;
						beforesize	= size;

						WinPE32TreeTableRecord TimeDateStamp				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> TimeDateStampItem	= new TreeItem<>(TimeDateStamp);
//						TimeDateStampItem.setExpanded(true);
						IMAGE_IMPORT_DESCRIPTORItem.getChildren().add(TimeDateStampItem);


						//0x08	DWORD	ForwarderChain
						name	= "ForwarderChain";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_IMPORT_DESCRIPTORForwarderChainNotes;
						beforesize	= size;

						WinPE32TreeTableRecord ForwarderChain				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> ForwarderChainItem	= new TreeItem<>(ForwarderChain);
//						ForwarderChainItem.setExpanded(true);
						IMAGE_IMPORT_DESCRIPTORItem.getChildren().add(ForwarderChainItem);


						//0x0c	DWORD	Name
						name	= "Name";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_IMPORT_DESCRIPTORNameNotes;
						beforesize	= size;

						WinPE32TreeTableRecord Name				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> NameItem	= new TreeItem<>(Name);
//						NameItem.setExpanded(true);
						IMAGE_IMPORT_DESCRIPTORItem.getChildren().add(NameItem);

						//DLL_NAME作成
						if(!value.equals("00000000")){
							makeImportDllName(NameItem, IMAGE_IMPORT_DESCRIPTOR, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x10	PIMAGE_THUNK_DATA	FirstThunk
						name	= "FirstThunk";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= PIMAGE_THUNK_DATA_SIZE;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_IMPORT_DESCRIPTORFirstThunkNotes;
						beforesize	= size;

						WinPE32TreeTableRecord FirstThunk				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> FirstThunkItem	= new TreeItem<>(FirstThunk);
//						FirstThunkItem.setExpanded(true);
						IMAGE_IMPORT_DESCRIPTORItem.getChildren().add(FirstThunkItem);

						//IMPORT_ADDRESS_TABLE作成
						if(!value.equals("00000000")){
							makeImportAddressTable(FirstThunkItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;

						count++;

					}while(!value.equals("00000000"));

				}
			}
		}
	}

	private void makeImportNameTable(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= 0;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		String strTmp	= "";
		int raw_v		= 0;

		if(magicNumber.equals("010B")) {	//PE32

			dataSize	= IMAGE_THUNK_DATA32_SIZE;

			do{
				//IMPORT_NAME_TABLE
				name		= "IMPORT_NAME_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA32_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= IMPORT_NAME_TABLENotes;
				beforesize	= 0;
				v			= 0;

				WinPE32TreeTableRecord IMPORT_NAME_TABLE				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> IMPORT_NAME_TABLEItem 	= new TreeItem<>(IMPORT_NAME_TABLE);
//				IMPORT_NAME_TABLEItem.setExpanded(true);
				item.getChildren().add(IMPORT_NAME_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	DWORD	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				v	= getStringToInt(value, false);
				if((v & 0x80000000) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(v & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= IMPORT_NAME_TABLEOrdinalNotes;
					IMPORT_NAME_TABLE.setName(IMPORT_NAME_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMPORT_NAME_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				IMPORT_NAME_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if((v & 0x80000000) == 0 && !value.equals("00000000")) { //AddressOfDataなら
					makeImageImportByName(recordItem, IMPORT_NAME_TABLE, value, strTmp);
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("00000000"));


		}else if(magicNumber.equals("020B")){	//PE32+

			dataSize	= IMAGE_THUNK_DATA64_SIZE;

			do{
				//IMPORT_NAME_TABLE
				name		= "IMPORT_NAME_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA64_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= IMPORT_NAME_TABLENotes;
				beforesize	= 0;

				WinPE32TreeTableRecord IMPORT_NAME_TABLE				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> IMPORT_NAME_TABLEItem 	= new TreeItem<>(IMPORT_NAME_TABLE);
//				IMPORT_NAME_TABLEItem.setExpanded(true);
				item.getChildren().add(IMPORT_NAME_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	ULONGLONG	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		= rva + beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				vl	= getStringToLong(value, false);
				if((vl & Long.MIN_VALUE) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(vl & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= IMPORT_NAME_TABLEOrdinalNotes;
					IMPORT_NAME_TABLE.setName(IMPORT_NAME_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(vl != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", (int)vl).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMPORT_NAME_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				IMPORT_NAME_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if((vl & Long.MIN_VALUE) == 0 && !value.equals("0000000000000000")) { //AddressOfDataなら
					makeImageImportByName(recordItem, IMPORT_NAME_TABLE, value.substring(8, 16), strTmp);
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("0000000000000000"));

		}
	}

	private void makeImageImportByName(TreeItem<WinPE32TreeTableRecord> item, WinPE32TreeTableRecord record, String strRVAAddr, String strRawAddr) {

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int offset		= 0;
		int rva			= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		int addr		= 0;

		if(magicNumber.equals("010B")) {	//PE32
			//IMAGE_IMPORT_BY_NAME
			name		= "IMAGE_IMPORT_BY_NAME";
			rawAddr		= startRawAddr;
			raw			= rawAddr;
			rva			= startRVA;
			offset		= 0x0;
			size		= 0;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
			notes		= IMAGE_IMPORT_BY_NAMENotes;
			beforesize	= 0;
			v			= 0;

			WinPE32TreeTableRecord IMAGE_IMPORT_BY_NAME					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> IMAGE_IMPORT_BY_NAMEItem 	= new TreeItem<>(IMAGE_IMPORT_BY_NAME);
//			IMAGE_IMPORT_BY_NAMEItem.setExpanded(true);
			item.getChildren().add(IMAGE_IMPORT_BY_NAMEItem);


			//0x00	WORD	Hint
			name		= "Hint";
			rawAddr		+= beforesize;
			raw			= rawAddr;
			offset		+= beforesize;
			rva			= startRVA + offset;
			size		= WORD;
			value		= "";
			//データ取得
			dataSize	= size;
			data		= getBintableBytes(raw, dataSize);
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= IMAGE_IMPORT_BY_NAMEHintNotes;
			beforesize	= size;
			v			= 0;

			WinPE32TreeTableRecord Hint					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> HintItem	= new TreeItem<>(Hint);
//			HintItem.setExpanded(true);
			IMAGE_IMPORT_BY_NAMEItem.getChildren().add(HintItem);


			//0x02	BYTE	NAME[1];
			name		= "NAME";
			rawAddr		+= beforesize;
			raw			= rawAddr;
			offset		+= beforesize;
			rva			= startRVA + offset;
			size		= 0;
			value		= "";
			analysis	= "";
			addr		= raw;
			do{
				//データ取得
				dataSize	= BYTE;
				data		= getBintableBytes(addr, dataSize);
				value		+= String.format("%02X", data[0]).toUpperCase();
				analysis	+= String.format("%c", data[0]);
				addr++;
				size++;
			}while(data[0] != 0);
			notes		= IMAGE_IMPORT_BY_NAMENAMENotes;
			beforesize	= size;
			v			= 0;

			WinPE32TreeTableRecord NAME					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NAMEItem	= new TreeItem<>(NAME);
//			NAMEItem.setExpanded(true);
			IMAGE_IMPORT_BY_NAMEItem.getChildren().add(NAMEItem);

			//IMAGE_IMPORT_BY_NAMEサイズ更新
			size	+= WORD;
			IMAGE_IMPORT_BY_NAME.setSize(String.format("%08X", size).toUpperCase());

			record.setName(record.getName()+":"+analysis);

		}else if(magicNumber.equals("020B")){	//PE32+
			//IMAGE_IMPORT_BY_NAME
			name		= "IMAGE_IMPORT_BY_NAME";
			rawAddr		= startRawAddr;
			raw			= rawAddr;
			offset		= 0x0;
			rva			= startRVA;
			size		= 0;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
			notes		= IMAGE_IMPORT_BY_NAMENotes;
			beforesize	= 0;
			v			= 0;

			WinPE32TreeTableRecord IMAGE_IMPORT_BY_NAME					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> IMAGE_IMPORT_BY_NAMEItem 	= new TreeItem<>(IMAGE_IMPORT_BY_NAME);
//			IMAGE_IMPORT_BY_NAMEItem.setExpanded(true);
			item.getChildren().add(IMAGE_IMPORT_BY_NAMEItem);


			//0x00	WORD	Hint
			name		= "Hint";
			rawAddr		+= beforesize;
			raw			= rawAddr;
			offset		+= beforesize;
			rva			= startRVA + offset;
			size		= WORD;
			value		= "";
			//データ取得
			dataSize	= size;
			data		= getBintableBytes(raw, dataSize);
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= IMAGE_IMPORT_BY_NAMEHintNotes;
			beforesize	= size;
			v			= 0;

			WinPE32TreeTableRecord Hint					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> HintItem	= new TreeItem<>(Hint);
//			HintItem.setExpanded(true);
			IMAGE_IMPORT_BY_NAMEItem.getChildren().add(HintItem);


			//0x02	BYTE	NAME[1];
			name		= "NAME";
			rawAddr		+= beforesize;
			raw			= rawAddr;
			offset		= offset + beforesize;
			rva			= startRVA + offset;
			size		= 0;
			value		= "";
			analysis	= "";
			addr		= raw;
			do{
				//データ取得
				dataSize	= BYTE;
				data		= getBintableBytes(addr, dataSize);
				value		+= String.format("%02X", data[0]).toUpperCase();
				analysis	+= String.format("%c", data[0]);
				addr++;
				size++;
			}while(data[0] != 0);
			notes		= IMAGE_IMPORT_BY_NAMENAMENotes;
			beforesize	= size;
			v			= 0;

			WinPE32TreeTableRecord NAME					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NAMEItem	= new TreeItem<>(NAME);
//			NAMEItem.setExpanded(true);
			IMAGE_IMPORT_BY_NAMEItem.getChildren().add(NAMEItem);

			//IMAGE_IMPORT_BY_NAMEサイズ更新
			size	+= WORD;
			IMAGE_IMPORT_BY_NAME.setSize(String.format("%08X", size).toUpperCase());

			record.setName(record.getName()+":"+analysis);
		}
	}

	private void makeImportDllName(TreeItem<WinPE32TreeTableRecord> item, WinPE32TreeTableRecord record, String strRVAAddr, String strRawAddr) {

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
//		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int offset		= 0;
		int rva			= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
//		long vl			= 0;
		String notes	= "";
		int addr		= 0;

		//0x00	BYTE	DllName[1];
		name		= "DllName";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		offset		= offset + beforesize;
		rva			= startRVA;
		size		= 0;
		value		= "";
		analysis	= "";
		addr		= raw;
		do{
			//データ取得
			dataSize	= BYTE;
			data		= getBintableBytes(addr, dataSize);
			value		+= String.format("%02X", data[0]).toUpperCase();
			analysis	+= String.format("%c", data[0]);
			addr++;
			size++;
		}while(data[0] != 0);
		notes		= IMPORTDllNameNotes;
		beforesize	= size;
		v			= 0;

		WinPE32TreeTableRecord DllName					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DllNameItem	= new TreeItem<>(DllName);
//		DllNameItem.setExpanded(true);
		item.getChildren().add(DllNameItem);

		record.setName(record.getName()+":"+analysis);

	}

	private void makeImportAddressTable(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= 0;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;

		String strTmp	= "";
		int raw_v		= 0;


		if(magicNumber.equals("010B")) {	//PE32

			dataSize	= IMAGE_THUNK_DATA32_SIZE;

			do{
				//IMPORT_ADDRESS_TABLE
				name		= "IMPORT_ADDRESS_TABLE";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA32_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;
				v			= 0;

				WinPE32TreeTableRecord IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(IMPORT_ADDRESS_TABLE);
//				IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	DWORD	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				v	= getStringToInt(value, false);
				if((v & 0x80000000) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(v & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= IMPORT_ADDRESS_TABLEOrdinalNotes;
					IMPORT_ADDRESS_TABLE.setName(IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMPORT_ADDRESS_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);


				//IMAGE_IMPORT_BY_NAME作成
				if((v & 0x80000000) == 0 && !value.equals("00000000")) { //AddressOfDataなら
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					int maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, IMPORT_ADDRESS_TABLE, value, strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

			}while(!value.equals("00000000"));


		}else if(magicNumber.equals("020B")){	//PE32+

			dataSize	= IMAGE_THUNK_DATA64_SIZE;

			do{
				//IMPORT_ADDRESS_TABLE
				name		= "IMPORT_ADDRESS_TABLE";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA64_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;

				WinPE32TreeTableRecord IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(IMPORT_ADDRESS_TABLE);
//				IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	ULONGLONG	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		= rva + beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				vl	= getStringToLong(value, false);
				if((vl & Long.MIN_VALUE) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(vl & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= IMPORT_ADDRESS_TABLEOrdinalNotes;
					IMPORT_ADDRESS_TABLE.setName(IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(vl != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", (int)vl).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= IMPORT_ADDRESS_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if((vl & Long.MIN_VALUE) == 0 && !value.equals("0000000000000000")) { //AddressOfDataなら
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					long maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, IMPORT_ADDRESS_TABLE, value.substring(8, 16), strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

			}while(!value.equals("0000000000000000"));

		}

	}

	private void makeImageResourceDirectory(TreeItem<WinPE32TreeTableRecord> item) {

		IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//レベル
		int level				= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA, IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					rawAddr	= getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false);
					raw		= rawAddr;
					rva		= getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RVA, false);

					makeResourceDirectory(item, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), level);
				}
			}
		}
	}

	private void makeResourceDirectory(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, int level) {

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//カウント
		int count		= 0;

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		//各エントリー数
		int numNameEntry		= 0;
		int numIdEntry			= 0;

		//レベルカウント
		level++;

		rawAddr	= getStringToInt(strRawAddr, false);
		raw		= rawAddr;
		rva		= getStringToInt(strRVAAddr, false);

		//データ取得
		data		= getBintableBytes(rawAddr, IMAGE_RESOURCE_DIRECTORY_SIZE);


		//IMAGE_RESOURCE_DIRECTORY
		name		= "IMAGE_RESOURCE_DIRECTORY";
		size		= IMAGE_RESOURCE_DIRECTORY_SIZE;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= IMAGE_RESOURCE_DIRECTORYNotes;
		beforesize	= 0;
		baseOffset	= offset;

		WinPE32TreeTableRecord IMAGE_RESOURCE_DIRECTORY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", raw-getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> IMAGE_RESOURCE_DIRECTORYItem 	= new TreeItem<>(IMAGE_RESOURCE_DIRECTORY);
//		IMAGE_RESOURCE_DIRECTORYItem.setExpanded(true);
		item.getChildren().add(IMAGE_RESOURCE_DIRECTORYItem);

		switch(level){
		case 1:
			IMAGE_RESOURCE_DIRECTORY.setName(IMAGE_RESOURCE_DIRECTORY.getName()+":level=1, Resource Type");
			break;
		case 2:
			IMAGE_RESOURCE_DIRECTORY.setName(IMAGE_RESOURCE_DIRECTORY.getName()+":level=2, Resource Identifier");
			break;
		case 3:
			IMAGE_RESOURCE_DIRECTORY.setName(IMAGE_RESOURCE_DIRECTORY.getName()+":level=3, Resource Language ID");
			break;
		default:
			IMAGE_RESOURCE_DIRECTORY.setName(IMAGE_RESOURCE_DIRECTORY.getName()+":level="+level);
			break;
		}


		//0x00	DWORD	Characteristics
		name	= "Characteristics";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_RESOURCE_DIRECTORYCharacteristicsNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//		CharacteristicsItem.setExpanded(true);
		IMAGE_RESOURCE_DIRECTORYItem.getChildren().add(CharacteristicsItem);


		//0x04	DWORD	TimeDateStamp
		name	= "TimeDateStamp";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		Date date 	= new Date(Long.parseLong(value, 16)*1000);
		analysis	= date.toString();
		notes		= IMAGE_RESOURCE_DIRECTORYTimeDateStampNotes;
		beforesize	= size;

		WinPE32TreeTableRecord TimeDateStamp				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> TimeDateStampItem	= new TreeItem<>(TimeDateStamp);
//		TimeDateStampItem.setExpanded(true);
		IMAGE_RESOURCE_DIRECTORYItem.getChildren().add(TimeDateStampItem);


		//0x08	WORD	MajorVersion
		name	= "MajorVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_RESOURCE_DIRECTORYMajorVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MajorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MajorVersionItem	= new TreeItem<>(MajorVersion);
//		MajorVersionItem.setExpanded(true);
		IMAGE_RESOURCE_DIRECTORYItem.getChildren().add(MajorVersionItem);


		//0x0A	WORD	MinorVersion
		name	= "MinorVersion";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= IMAGE_RESOURCE_DIRECTORYMinorVersionNotes;
		beforesize	= size;

		WinPE32TreeTableRecord MinorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> MinorVersionItem	= new TreeItem<>(MinorVersion);
//		MinorVersionItem.setExpanded(true);
		IMAGE_RESOURCE_DIRECTORYItem.getChildren().add(MinorVersionItem);


		//0x0C	WORD	NumberOfNameEntries
		name	= "NumberOfNameEntries";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= Integer.toString(v);
		notes		= IMAGE_RESOURCE_DIRECTORYNumberOfNameEntriesNotes;
		beforesize	= size;
		numNameEntry	= v;

		WinPE32TreeTableRecord NumberOfNameEntries					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> NumberOfNameEntriesItem	= new TreeItem<>(NumberOfNameEntries);
//		NumberOfNameEntriesItem.setExpanded(true);
		IMAGE_RESOURCE_DIRECTORYItem.getChildren().add(NumberOfNameEntriesItem);


		//0x0E	WORD	NumberOfIdEntries
		name	= "NumberOfIdEntries";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		v			= getStringToInt(value, false);
		analysis	= Integer.toString(v);
		notes		= IMAGE_RESOURCE_DIRECTORYNumberOfIdEntriesNotes;
		beforesize	= size;
		numIdEntry	= v;

		WinPE32TreeTableRecord NumberOfIdEntries				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> NumberOfIdEntriesItem	= new TreeItem<>(NumberOfIdEntries);
//		NumberOfIdEntriesItem.setExpanded(true);
		IMAGE_RESOURCE_DIRECTORYItem.getChildren().add(NumberOfIdEntriesItem);

		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;

		//RESOURCE_DIRECTORY_ENTRY作成
		makeResourceDirectoryEntryName(IMAGE_RESOURCE_DIRECTORYItem, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), level, numNameEntry);

		if(numNameEntry>0){
			beforesize	= RESOURCE_DIRECTORY_ENTRY_SIZE*numNameEntry;

			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
		}

		//RESOURCE_DIRECTORY_ENTRY作成
		makeResourceDirectoryEntryId(IMAGE_RESOURCE_DIRECTORYItem, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), level, numIdEntry);

	}

	private void makeResourceDirectoryEntryName(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, int level, int numNameEntry) {

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//データ取得
		dataSize	= RESOURCE_DIRECTORY_ENTRY_SIZE*numNameEntry;
		data		= getBintableBytes(startRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= rawAddr;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//オフセット
		int baseOffset	= 0;

		//NameRVA用
		boolean	nameOffsetFlag	= false;
		int nameOffset			= 0;

		//DataEntryRVA用
		boolean subdirectoryOffsetFlag	= false;
		boolean dataEntryOffsetFlag		= false;
		int offsetToDirectory			= 0;
		int	offsetToData				= 0;

		//保存用
		String NAME	= "";


		for(int j=0; j<numNameEntry; j++){
			//初期化
			nameOffsetFlag			= false;
			nameOffset				= 0;
			subdirectoryOffsetFlag	= false;
			dataEntryOffsetFlag		= false;
			offsetToDirectory		= 0;
			offsetToData			= 0;


			//RESOURCE_DIRECTORY_ENTRY
			name		= "RESOURCE_DIRECTORY_ENTRY(NAME)["+j+"]";
			rawAddr		+= beforesize;
			raw			= rawAddr;
			rva			+= beforesize;
			offset		+= beforesize;
			size		= RESOURCE_DIRECTORY_ENTRY_SIZE;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
			notes		= RESOURCE_DIRECTORY_ENTRYNotes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord RESOURCE_DIRECTORY_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", raw-getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RESOURCE_DIRECTORY_ENTRYItem 	= new TreeItem<>(RESOURCE_DIRECTORY_ENTRY);
//			RESOURCE_DIRECTORY_ENTRYItem.setExpanded(true);
			item.getChildren().add(RESOURCE_DIRECTORY_ENTRYItem);


			//0x00	DWORD	NameOffset
			name	= "NameOffset";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v	= getStringToInt(value, false);
			if((v & 0x80000000) != 0){	//Nameが存在すれば
				nameOffset	= v&0x7FFFFFFF;
				analysis	= "NameOffset=0x" + String.format("%08X", nameOffset).toUpperCase();

				//nameRVAFlagをtrueにする
				nameOffsetFlag	= true;
			}
			notes		= RESOURCE_DIRECTORY_ENTRYNameOffsetNotes;
			beforesize	= size;

			WinPE32TreeTableRecord NameOffset				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> NameOffsetItem	= new TreeItem<>(NameOffset);
//			NameOffsetItem.setExpanded(true);
			RESOURCE_DIRECTORY_ENTRYItem.getChildren().add(NameOffsetItem);

			//NameRVAなら、RESOURCE_DIRECTRY_STRING作成
			if(nameOffsetFlag){
				NAME = makeResourceDirectoryString(NameOffsetItem, String.format("%08X", getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+nameOffset).toUpperCase(), String.format("%08X", getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+nameOffset).toUpperCase());

				RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":Name="+NAME);
			}


			//0x04	DWORD	DataEntryOffset/SubdirectoryOffset
			name	= "";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v	= getStringToInt(value, false);
			if((v & 0x80000000) != 0){	//SubdirectoryOffsetなら
				name				= "SubdirectoryOffset";
				offsetToDirectory	= v&0x7FFFFFFF;
				analysis			= "OffsetToDirectory=0x"+String.format("%08X", offsetToDirectory).toUpperCase();	//The lower 32bits are address of another resource directory table
				notes				= RESOURCE_DIRECTORY_ENTRYSubdirectoryOffsetNotes;

				//subdirectoryOffsetFlagをtrueにする
				subdirectoryOffsetFlag	= true;
			}else{	//DataEntryOffsetなら
				name			= "DataEntryOffset";
				offsetToData	= v;
				analysis		= "OffsetToData=0x"+String.format("%08X", v).toUpperCase();
				notes			= RESOURCE_DIRECTORY_ENTRYDataEntryOffsetNotes;

				//dataEntryOffsetFlagをtrueにする
				dataEntryOffsetFlag	= true;
			}
			beforesize	= size;

			WinPE32TreeTableRecord DataEntryOffsetSubdirectoryOffset				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DataEntryOffsetSubdirectoryOffsetItem	= new TreeItem<>(DataEntryOffsetSubdirectoryOffset);
//			DataEntryOffsetSubdirectoryOffsetItem.setExpanded(true);
			RESOURCE_DIRECTORY_ENTRYItem.getChildren().add(DataEntryOffsetSubdirectoryOffsetItem);

			if(subdirectoryOffsetFlag){	//SubdirectoryOffsetならRESOURCE_DIRECTORYを作成
				makeResourceDirectory(DataEntryOffsetSubdirectoryOffsetItem, String.format("%08X", getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToDirectory).toUpperCase(), String.format("%08X",  getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToDirectory).toUpperCase(), level);
			}else if(dataEntryOffsetFlag){	//DataEntryRVAなら、RESOURCE_DATA_ENTRY作成
				makeResourceDataEntry(DataEntryOffsetSubdirectoryOffsetItem, String.format("%08X", getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToData).toUpperCase(), String.format("%08X",  getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToData).toUpperCase());
			}
		}
	}

	private void makeResourceDirectoryEntryId(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, int level, int numIdEntry) {

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//データ取得
		dataSize	= RESOURCE_DIRECTORY_ENTRY_SIZE*numIdEntry;
		data		= getBintableBytes(startRawAddr, dataSize);

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= rawAddr;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//オフセット
		int baseOffset	= 0;

		//DataEntryOffset用
		boolean subdirectoryOffsetFlag	= false;
		boolean dataEntryOffsetFlag		= false;
		int offsetToDirectory			= 0;
		int	offsetToData				= 0;

		//保存用
		int id	= 0;


		for(int j=0; j<numIdEntry; j++){
			//初期化
			subdirectoryOffsetFlag	= false;
			dataEntryOffsetFlag		= false;
			offsetToDirectory		= 0;
			offsetToData			= 0;


			//RESOURCE_DIRECTORY_ENTRY
			name		= "RESOURCE_DIRECTORY_ENTRY(ID)["+j+"]";
			rawAddr		+= beforesize;
			raw			= rawAddr;
			rva			+= beforesize;
			offset		+= beforesize;
			size		= RESOURCE_DIRECTORY_ENTRY_SIZE;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
			notes		= RESOURCE_DIRECTORY_ENTRYNotes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord RESOURCE_DIRECTORY_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", raw-getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> RESOURCE_DIRECTORY_ENTRYItem 	= new TreeItem<>(RESOURCE_DIRECTORY_ENTRY);
//			RESOURCE_DIRECTORY_ENTRYItem.setExpanded(true);
			item.getChildren().add(RESOURCE_DIRECTORY_ENTRYItem);


			//0x00	DWORD	ID
			name	= "ID";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v			= getStringToInt(value, false);
			id			= v;
			analysis	+= "ID="+id;
			notes		= RESOURCE_DIRECTORY_ENTRYIDNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ID				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> IDItem	= new TreeItem<>(ID);
//			IDItem.setExpanded(true);
			RESOURCE_DIRECTORY_ENTRYItem.getChildren().add(IDItem);

			if(level==1){
				switch(id){
				case 1:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=cursor");
					break;
				case 2:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=bitmap");
					break;
				case 3:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=icon");
					break;
				case 4:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=menu");
					break;
				case 5:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=dialog box");
					break;
				case 6:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=string table entry");
					break;
				case 7:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=font directory");
					break;
				case 8:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=font");
					break;
				case 9:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=accelerator table");
					break;
				case 10:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=application defined resource (raw data)");
					break;
				case 11:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=message table entry");
					break;
				case 12:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=group cursor");
					break;
				case 14:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=group icon");
					break;
				case 16:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=version information");
					break;
				case 17:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=dlginclude");
					break;
				case 19:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=plug and play resource");
					break;
				case 20:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=VXD");
					break;
				case 21:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=animated cursor");
					break;
				case 22:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=animated icon");
					break;
				case 23:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=HTML");
					break;
				case 24:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v+", Type=side-by-side assembly manifest");
					break;
				default:
					RESOURCE_DIRECTORY_ENTRY.setName(RESOURCE_DIRECTORY_ENTRY.getName()+":ID="+v);
					break;
				}
			}


			//0x04	DWORD	DataEntryOffset/SubdirectoryOffset
			name	= "";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			offset	+= beforesize;
			rva		+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			v	= getStringToInt(value, false);
			if((v & 0x80000000) != 0){	//SubdirectoryOffsetなら
				name				= "SubdirectoryOffset";
				offsetToDirectory	= v&0x7FFFFFFF;
				analysis			= "OffsetToDirectory=0x"+String.format("%08X", offsetToDirectory).toUpperCase();	//The lower 32bits are address of another resource directory table
				notes				= RESOURCE_DIRECTORY_ENTRYSubdirectoryOffsetNotes;

				//subdirectoryOffsetFlagをtrueにする
				subdirectoryOffsetFlag	= true;
			}else{	//DataEntryOffsetなら
				name			= "DataEntryOffset";
				offsetToData	= v;
				analysis		= "OffsetToData=0x"+String.format("%08X", v).toUpperCase();
				notes			= RESOURCE_DIRECTORY_ENTRYDataEntryOffsetNotes;

				//dataEntryOffsetFlagをtrueにする
				dataEntryOffsetFlag	= true;
			}
			beforesize	= size;

			WinPE32TreeTableRecord DataEntryOffsetSubdirectoryOffset				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> DataEntryOffsetSubdirectoryOffsetItem	= new TreeItem<>(DataEntryOffsetSubdirectoryOffset);
//			DataEntryOffsetSubdirectoryOffsetItem.setExpanded(true);
			RESOURCE_DIRECTORY_ENTRYItem.getChildren().add(DataEntryOffsetSubdirectoryOffsetItem);

			if(subdirectoryOffsetFlag){	//SubdirectoryOffsetならRESOURCE_DIRECTORYを作成
				makeResourceDirectory(DataEntryOffsetSubdirectoryOffsetItem, String.format("%08X", getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToDirectory).toUpperCase(), String.format("%08X",  getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToDirectory).toUpperCase(), level);
			}else if(dataEntryOffsetFlag){	//DataEntryRVAなら、RESOURCE_DATA_ENTRY作成
				makeResourceDataEntry(DataEntryOffsetSubdirectoryOffsetItem, String.format("%08X", getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToData).toUpperCase(), String.format("%08X",  getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)+offsetToData).toUpperCase());
			}
		}
	}

	private String makeResourceDirectoryString(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= 0;
		int raw			= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//オフセット
		int baseOffset	= 0;

		//文字列の長さ
		int stringLenght	= 0;

		//カウント
		int sizeCount	= 0;

		//保存用
		String NAME	= "";


		//RESOURCE_DIRECTORY_STRING
		name		= "RESOURCE_DIRECTORY_STRING";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		rva			= startRVA;
		offset		= 0;
		size		= 0;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= RESOURCE_DIRECTRY_STRINGNotes;
		beforesize	= 0;
		baseOffset	= offset;

		WinPE32TreeTableRecord RESOURCE_DIRECTORY_STRING				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", raw-getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> RESOURCE_DIRECTORY_STRINGItem 	= new TreeItem<>(RESOURCE_DIRECTORY_STRING);
//		RESOURCE_DIRECTORY_STRINGItem.setExpanded(true);
		item.getChildren().add(RESOURCE_DIRECTORY_STRINGItem);


		//データ取得
		dataSize	= WORD;
		data		= getBintableBytes(startRawAddr, dataSize);

		//0x00	WORD	Length
		name	= "Length";
		rawAddr	= startRawAddr;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= WORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis		= "";
		v				= getStringToInt(value, false);
		stringLenght	= v;
		analysis		= Integer.toString(v)+" charactors";
		notes			= RESOURCE_DIRECTRY_STRINGLengthNotes;
		beforesize		= size;
		sizeCount		+= size;

		WinPE32TreeTableRecord Length				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> LengthItem	= new TreeItem<>(Length);
//		LengthItem.setExpanded(true);
		RESOURCE_DIRECTORY_STRINGItem.getChildren().add(LengthItem);

		//データ再取得
		dataSize	= WORD+stringLenght*WORD;
		data		= getBintableBytes(startRawAddr, dataSize);


		//0x04	variable	UnicodeString
		name		= "UnicodeString";
		rawAddr		+= beforesize;
		raw			= rawAddr;
		rva			+= beforesize;
		offset		+= beforesize;
		size		= stringLenght * WORD;
		value		= "";
		analysis	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value		+= String.format("%02X", data[i]).toUpperCase();
		}
		for(int i=offset-1; i<offset+size; i++){
			analysis	+= String.format("%c", data[i]);
			NAME		+= String.format("%c", data[i]);
		}
		notes		= RESOURCE_DIRECTRY_STRINGUnicodeStringNotes;
		beforesize	= size;
		sizeCount	+= size;

		WinPE32TreeTableRecord UnicodeString				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> UnicodeStringItem	= new TreeItem<>(UnicodeString);
//		UnicodeStringItem.setExpanded(true);
		RESOURCE_DIRECTORY_STRINGItem.getChildren().add(UnicodeStringItem);


		//サイズ設定
		RESOURCE_DIRECTORY_STRING.setSize(String.format("%08X", sizeCount).toUpperCase());

		return NAME;
	}

	private void makeResourceDataEntry(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= 0;
		int raw			= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//オフセット
		int baseOffset	= 0;

		//
		int resourceDataRVAAddr	= 0;
		int resourceDataRawAddr	= 0;
		int resourceDataSize	= 0;

		String strTmp	= "";
		int raw_v		= 0;

		//データ取得
		dataSize	= RESOURCE_DATA_ENTRY_SIZE;
		data		= getBintableBytes(startRawAddr, dataSize);


		//RESOURCE_DATA_ENTRY
		name		= "RESOURCE_DATA_ENTRY";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		rva			= startRVA;
		offset		= 0;
		size		= 0;
		value		= "";
		analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
		notes		= RESOURCE_DATA_ENTRYNotes;
		beforesize	= 0;
		baseOffset	= offset;

		WinPE32TreeTableRecord RESOURCE_DATA_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", raw-getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> RESOURCE_DATA_ENTRYItem 	= new TreeItem<>(RESOURCE_DATA_ENTRY);
//		RESOURCE_DATA_ENTRYItem.setExpanded(true);
		item.getChildren().add(RESOURCE_DATA_ENTRYItem);


		//0x00	DWORD	DataRVA
		name	= "DataRVA";
		rawAddr	= startRawAddr;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis			= "";
		v					= getStringToInt(value, false);
		resourceDataRVAAddr	= v;
		if(v != 0){
			strTmp				= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
			raw_v				= getStringToInt(strTmp, false);
			resourceDataRawAddr	= raw_v;
			analysis	= "Raw=0x" + strTmp;
		}
		notes		= RESOURCE_DATA_ENTRYDataRVANotes;
		beforesize	= size;

		WinPE32TreeTableRecord DataRVA					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DataRVAItem	= new TreeItem<>(DataRVA);
//		DataRVAItem.setExpanded(true);
		RESOURCE_DATA_ENTRYItem.getChildren().add(DataRVAItem);

		strTmp	= "";
		raw_v	= 0;


		//0x04	DWORD	Size
		name	= "Size";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis			= "";
		v					= getStringToInt(value, false);
		resourceDataSize	= v;
		analysis			= Integer.toString(v)+" bytes";
		notes				= RESOURCE_DATA_ENTRYSizeNotes;
		beforesize			= size;

		WinPE32TreeTableRecord Size					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> SizeItem	= new TreeItem<>(Size);
//		SizeItem.setExpanded(true);
		RESOURCE_DATA_ENTRYItem.getChildren().add(SizeItem);


		//0x08	DWORD	CodePage
		name	= "CodePage";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= RESOURCE_DATA_ENTRYCodePageNotes;
		beforesize	= size;

		WinPE32TreeTableRecord CodePage					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> CodePageItem	= new TreeItem<>(CodePage);
//		CodePageItem.setExpanded(true);
		RESOURCE_DATA_ENTRYItem.getChildren().add(CodePageItem);


		//0x0C	DWORD	Reserved
		name	= "Reserved";
		rawAddr	+= beforesize;
		raw		= rawAddr;
		rva		+= beforesize;
		offset	+= beforesize;
		size	= DWORD;
		value	= "";
		for(int i=offset+size-1; i>=offset; i-- ){
			value	+= String.format("%02X", data[i]).toUpperCase();
		}
		analysis	= "";
		notes		= RESOURCE_DATA_ENTRYReservedNotes;
		beforesize	= size;

		WinPE32TreeTableRecord Reserved					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> ReservedItem	= new TreeItem<>(Reserved);
//		DataRVAItem.setExpanded(true);
		RESOURCE_DATA_ENTRYItem.getChildren().add(ReservedItem);


		//RESOURCE_DATA作成
		name		= "RESOURCE_DATA";
		rva			= resourceDataRVAAddr;
		rawAddr		= resourceDataRawAddr;
		raw			= rawAddr;
		offset		= 0;
		size		= resourceDataSize;
		value		= "";
		analysis	= "";
		notes		= RESOURCE_DATANotes;
		beforesize	= 0;

		WinPE32TreeTableRecord RESOURCE_DATA				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", raw-getStringToInt(IMAGE_DIRECTORY_ENTRY_RESOURCE_RAW, false)).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> RESOURCE_DATAItem 	= new TreeItem<>(RESOURCE_DATA);
//		RESOURCE_DATAItem.setExpanded(true);
		DataRVAItem.getChildren().add(RESOURCE_DATAItem);

	}

	private void makeImageRuntimeFunctionEntry(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_EXCEPTION_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;


		//設定用変数
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;

		//カウント
		int count		= 0;
		int sizeCount	= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA, IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_EXCEPTION_RAW, false);
					raw			= rawAddr;
					rva			= getStringToInt(IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA, false);

					//データオフセット設定
					offset	= 0;

					//カウント
					count	= 0;
					sizeCount	= 0;


					while(sizeCount<IMAGE_DIRECTORY_ENTRY_EXCEPTION_RVA_SIZE){

						if(targetPlatform.equals("0166")){	// MIPS little endian

							makeFunctionTableEntry(item, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), section, count);

							//サイズ
							rawAddr		+= IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE;
							raw			= rawAddr;
							rva			+= IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE;
							offset		+= IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE;
							sizeCount	+= IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE;

						}else if(targetPlatform.equals("01C0") ||	//ARM little endian
								 targetPlatform.equals("01F0") ||	//Power PC little endian
								 targetPlatform.equals("01A2") ||	//Hitachi SH3
								 targetPlatform.equals("01A6")){	//Hitachi SH4

							makeFunctionTableEntry(item, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), section, count);

							//サイズ
							rawAddr		+= IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE;
							raw			= rawAddr;
							rva			+= IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE;
							offset		+= IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE;
							sizeCount	+= IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE;

						}else if(targetPlatform.equals("8664") || 	//x64
								 targetPlatform.equals("0200")){	//Intel Itanium processor family

							makeFunctionTableEntry(item, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), section, count);

							//サイズ
							rawAddr		+= IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE;
							raw			= rawAddr;
							rva			+= IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE;
							offset		+= IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE;
							sizeCount	+= IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE;

						}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only

							makeFunctionTableEntry(item, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), section, count);

							//サイズ
							rawAddr		+= IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE;
							raw			= rawAddr;
							rva			+= IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE;
							offset		+= IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE;
							sizeCount	+= IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE;

						}else{

							//他の場合はなにもしない
							break;

						}

						count++;
					}
				}
			}
		}
	}

	private void makeFunctionTableEntry(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, String strOffset, Section section, int count) {

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		//保存用
		String strTmp	= "";

		if(targetPlatform.equals("0166")){	// MIPS little endian

			//開始アドレス設定
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			rva			= getStringToInt(strRVAAddr, false);
			offset		= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE);


			//FUNCTION_TABLE_ENTRY
			name		= "FUNCTION_TABLE_ENTRY(MIPS32bit)["+count+"]";
			size		= IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
			notes		= FUNCTION_TABLE_ENTRY_MIPS32Notes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord FUNCTION_TABLE_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), strOffset, String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FUNCTION_TABLE_ENTRYItem 	= new TreeItem<>(FUNCTION_TABLE_ENTRY);
//			FUNCTION_TABLE_ENTRYItem.setExpanded(true);
			item.getChildren().add(FUNCTION_TABLE_ENTRYItem);


			//0x00	DWORD	BeginAddress
			name	= "BeginAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "BeginAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_MIPS32BeginAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord BeginAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> BeginAddressItem	= new TreeItem<>(BeginAddress);
//			BeginAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(BeginAddressItem);


			//0x04	DWORD	EndAddress
			name	= "EndAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "EndAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_MIPS32EndAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord EndAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> EndAddressItem	= new TreeItem<>(EndAddress);
//			EndAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(EndAddressItem);


			//0x08	DWORD	ExceptionHandler
			name	= "ExceptionHandler";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_MIPS32ExceptionHandlerNotes;
			beforesize	= size;

			WinPE32TreeTableRecord ExceptionHandler					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ExceptionHandlerItem	= new TreeItem<>(ExceptionHandler);
//			ExceptionHandlerItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(ExceptionHandlerItem);


			//0x0C	DWORD	HandlerData
			name	= "HandlerData";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_MIPS32HandlerDataNotes;
			beforesize	= size;

			WinPE32TreeTableRecord HandlerData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> HandlerDataItem	= new TreeItem<>(HandlerData);
//			HandlerDataItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(HandlerDataItem);


			//0x10	DWORD	PrologEndAddress
			name	= "PrologEndAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_MIPS32PrologEndAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord PrologEndAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PrologEndAddressItem	= new TreeItem<>(PrologEndAddress);
//			PrologEndAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(PrologEndAddressItem);

		}else if(targetPlatform.equals("01C0") ||	//ARM little endian
				 targetPlatform.equals("01F0") ||	//Power PC little endian
				 targetPlatform.equals("01A2") ||	//Hitachi SH3
				 targetPlatform.equals("01A6")){	//Hitachi SH4

			//開始アドレス設定
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			rva			= getStringToInt(strRVAAddr, false);
			offset		= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE);


			//FUNCTION_TABLE_ENTRY
			name		= "FUNCTION_TABLE_ENTRY(WindowsCE)["+count+"]";
			size		= IMAGE_CE_RUNTIME_FUNCTION_ENTRY_SIZE;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
			notes		= FUNCTION_TABLE_ENTRY_CENotes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord FUNCTION_TABLE_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), strOffset, String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FUNCTION_TABLE_ENTRYItem 	= new TreeItem<>(FUNCTION_TABLE_ENTRY);
//			FUNCTION_TABLE_ENTRYItem.setExpanded(true);
			item.getChildren().add(FUNCTION_TABLE_ENTRYItem);


			//0x00	DWORD	BeginAddress
			name	= "BeginAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "BeginAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_CEBeginAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord BeginAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> BeginAddressItem	= new TreeItem<>(BeginAddress);
//			BeginAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(BeginAddressItem);


			//0x04	8bits	PrologLength
			name	= "PrologLength";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= BYTE;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_CEPrologLengthNotes;
			beforesize	= size;

			WinPE32TreeTableRecord PrologLength					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> PrologLengthItem	= new TreeItem<>(PrologLength);
//			PrologLengthItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(PrologLengthItem);


			//0x05	22bits	FunctionLength
			name	= "FunctionLength";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= BYTE*3;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				if(i==offset+size-1){
					value	+= String.format("%02X", data[i]&0xC).toUpperCase();
				}else{
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
			}
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_CEFunctionLengthNotes;
			beforesize	= size;

			WinPE32TreeTableRecord FunctionLength				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FunctionLengthItem	= new TreeItem<>(FunctionLength);
//			FunctionLengthItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(FunctionLengthItem);


			//0x07	1bit	32-bitFlag
			name	= "32-bitFlag";
			value	= "";
			value	= String.format("%01X", data[offset+size-1]&0x2).toUpperCase();
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_CEbitFlagNotes;

			WinPE32TreeTableRecord bitFlag					= new WinPE32TreeTableRecord(name, String.format("%08X", raw+2).toUpperCase(), String.format("%08X", rva+2).toUpperCase(), String.format("%08X", offset-baseOffset+2).toUpperCase(), String.format("%08X", BYTE).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> bitFlagItem	= new TreeItem<>(bitFlag);
//			bitFlagItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(bitFlagItem);


			//0x07	1bit	ExceptionFlag
			name	= "ExceptionFlag";
			value	= "";
			value	= String.format("%01X", data[offset+size-1]&0x1).toUpperCase();
			analysis	= "";
			notes		= FUNCTION_TABLE_ENTRY_CEExceptionFlagNotes;

			WinPE32TreeTableRecord ExceptionFlag				= new WinPE32TreeTableRecord(name, String.format("%08X", raw+2).toUpperCase(), String.format("%08X", rva+2).toUpperCase(), String.format("%08X", offset-baseOffset+2).toUpperCase(), String.format("%08X", BYTE).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ExceptionFlagItem	= new TreeItem<>(ExceptionFlag);
//			ExceptionFlagItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(ExceptionFlagItem);

		}else if(targetPlatform.equals("8664") || 	//x64
				 targetPlatform.equals("0200")){	//Intel Itanium processor family

			//開始アドレス設定
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			rva			= getStringToInt(strRVAAddr, false);
			offset		= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE);


			//FUNCTION_TABLE_ENTRY
			name		= "FUNCTION_TABLE_ENTRY(x64)["+count+"]";
			size		= IMAGE_RUNTIME_FUNCTION_ENTRY_SIZE;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
			notes		= FUNCTION_TABLE_ENTRY_x64Notes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord FUNCTION_TABLE_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), strOffset, String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FUNCTION_TABLE_ENTRYItem 	= new TreeItem<>(FUNCTION_TABLE_ENTRY);
//			FUNCTION_TABLE_ENTRYItem.setExpanded(true);
			item.getChildren().add(FUNCTION_TABLE_ENTRYItem);


			//0x00	DWORD	BeginAddress
			name	= "BeginAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "BeginAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_x64BeginAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord BeginAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> BeginAddressItem	= new TreeItem<>(BeginAddress);
//			BeginAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(BeginAddressItem);

			strTmp	= "";
			strTmp	+= ":"+"BeginAddress=0x"+String.format("%08X", v).toUpperCase();


			//0x04	DWORD	EndAddress
			name	= "EndAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "EndAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_x64EndAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord EndAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> EndAddressItem	= new TreeItem<>(EndAddress);
//			EndAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(EndAddressItem);

			strTmp	+= ", "+"EndAddress=0x"+String.format("%08X", v).toUpperCase();


			//0x08	DWORD	UnwindInformation
			name	= "UnwindInformation";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "UnwindInformation=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_x64UnwindInformationNotes;
			beforesize	= size;

			WinPE32TreeTableRecord UnwindInformation					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> UnwindInformationItem	= new TreeItem<>(UnwindInformation);
//			UnwindInformationItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(UnwindInformationItem);

			strTmp	+= ", "+"UnwindInformation=0x"+String.format("%08X", v).toUpperCase();
			FUNCTION_TABLE_ENTRY.setName(FUNCTION_TABLE_ENTRY.getName()+strTmp);


			//UNWIND_INFO
			makeUnwindInfo(UnwindInformationItem, String.format("%08X", v).toUpperCase());

		}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only

			//開始アドレス設定
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			rva			= getStringToInt(strRVAAddr, false);
			offset		= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE);


			//FUNCTION_TABLE_ENTRY
			name		= "FUNCTION_TABLE_ENTRY(ARMv7)["+count+"]";
			size		= IMAGE_ARMV7_RUNTIME_FUNCTION_ENTRY_SIZE;
			value		= "";
			analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
			notes		= FUNCTION_TABLE_ENTRY_ARMV7Notes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord FUNCTION_TABLE_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FUNCTION_TABLE_ENTRYItem 	= new TreeItem<>(FUNCTION_TABLE_ENTRY);
//			FUNCTION_TABLE_ENTRYItem.setExpanded(true);
			item.getChildren().add(FUNCTION_TABLE_ENTRYItem);


			//0x00	DWORD	BeginAddress
			name	= "BeginAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "BeginAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_ARMV7BeginAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord BeginAddress					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> BeginAddressItem	= new TreeItem<>(BeginAddress);
//			BeginAddressItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(BeginAddressItem);

			strTmp	= "";
			strTmp	+= ":"+"BeginAddress=0x"+String.format("%08X", v).toUpperCase();


			//0x04	DWORD	UnwindInformation
			name	= "UnwindInformation";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= DWORD;
			value	= "";
			for(int i=offset+size-1; i>=offset; i-- ){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "UnwindInformation=0x"+String.format("%08X", v).toUpperCase();
			notes		= FUNCTION_TABLE_ENTRY_ARMV7UnwindInformationNotes;
			beforesize	= size;

			WinPE32TreeTableRecord UnwindInformation				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> UnwindInformationItem	= new TreeItem<>(UnwindInformation);
//			UnwindInformationItem.setExpanded(true);
			FUNCTION_TABLE_ENTRYItem.getChildren().add(UnwindInformationItem);

			strTmp	+= ", "+"UnwindInformation=0x"+String.format("%08X", v).toUpperCase();
			FUNCTION_TABLE_ENTRY.setName(FUNCTION_TABLE_ENTRY.getName()+strTmp);


			makeUnwindInfo(UnwindInformationItem, String.format("%08X", v).toUpperCase());

		}else{
			//他の場合はなにもしない
		}
	}

	private void makeUnwindInfo(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr) {

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		byte vb			= 0;
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		//保存用
		byte flag					= 0;
		int count_of_unwind_codes	= 0;


		while(iterator.hasNext()){
			section	= (Section)iterator.next();

			//取得したセクションにデータがあれば作る
			if(section.addrCheck(strRVAAddr, 1)){

				//セクション情報取得
				startSectionRawAddr	= section.getRawAddress();
				sectionRawSize		= section.getRawSize();
				startSectionRVA		= section.getVirtualAddress();
				sectionRVASize		= section.getVirtualSize();
				addrDiff			= section.getDiff();


				if(targetPlatform.equals("8664") || 	//x64
				   targetPlatform.equals("0200")){	//Intel Itanium processor family

					//開始アドレス設定
					rva			= getStringToInt(strRVAAddr, false);
					rawAddr		= rva-addrDiff;
					raw			= rawAddr;
					offset		= 0;

					//データ取得
					data		= getBintableBytes(rawAddr, IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY_SIZE);


					//UNWIND_INFO
					name		= "UNWIND_INFO";
					size		= 0;
					value		= "";
					analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
					notes		= UNWIND_INFONotes;
					beforesize	= 0;
					baseOffset	= offset;

					WinPE32TreeTableRecord UNWIND_INFO					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> UNWIND_INFOItem 	= new TreeItem<>(UNWIND_INFO);
//					UNWIND_INFOItem.setExpanded(true);
					item.getChildren().add(UNWIND_INFOItem);


					//0x00	UBYTE:3	Version
					name	= "Version";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= UBYTE;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vb		= data[offset+size-1];
					analysis	= "";
					analysis	+= (byte)(vb&0x07);
					notes		= UNWIND_INFOVersionNotes;
					beforesize	= size;

					WinPE32TreeTableRecord Version					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> VersionItem	= new TreeItem<>(Version);
//					VersionItem.setExpanded(true);
					UNWIND_INFOItem.getChildren().add(VersionItem);


					//0x00	UBYTE:5	Flags
					name	= "Flags";
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vb		= data[offset+size-1];
					flag	= (byte)((vb&0xf8)>>3);
					analysis	= "";
					if(flag==UNW_FLAG_NHANDLER){
						analysis	+= "UNW_FLAG_NHANDLER(0x0)\n";
					}
					if((flag&UNW_FLAG_EHANDLER)!=0){
						analysis	+= "UNW_FLAG_EHANDLER(0x1)\n";
					}
					if((flag&UNW_FLAG_UHANDLER)!=0){
						analysis	+= "UNW_FLAG_UHANDLER(0x2)\n";
					}
					if((flag&UNW_FLAG_CHAININFO)!=0){
						analysis	+= "UNW_FLAG_CHAININFO(0x4)\n";
					}
					notes		= UNWIND_INFOFlagsNotes;

					WinPE32TreeTableRecord Flags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> FlagsItem	= new TreeItem<>(Flags);
//					FlagsItem.setExpanded(true);
					UNWIND_INFOItem.getChildren().add(FlagsItem);


					//0x01	UBYTE	SizeOfProlog
					name	= "SizeOfProlog";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= UBYTE;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vb		= data[offset+size-1];
					analysis	= "";
					analysis	+= (byte)(vb&0xff)+" bytes";
					notes		= UNWIND_INFOSizeOfPrologNotes;
					beforesize	= size;

					WinPE32TreeTableRecord SizeOfProlog					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> SizeOfPrologItem	= new TreeItem<>(SizeOfProlog);
//					SizeOfPrologItem.setExpanded(true);
					UNWIND_INFOItem.getChildren().add(SizeOfPrologItem);


					//0x02	UBYTE	CountOfUnwindCodes
					name	= "CountOfUnwindCodes";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= UBYTE;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vb						= data[offset+size-1];
					count_of_unwind_codes	= (byte)(vb&0xff);
					analysis	= "";
					analysis	+= "count_of_unwind_codes="+count_of_unwind_codes;
					notes		= UNWIND_INFOCountOfUnwindCodesNotes;
					beforesize	= size;

					WinPE32TreeTableRecord CountOfUnwindCodes				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> CountOfUnwindCodesItem	= new TreeItem<>(CountOfUnwindCodes);
//					CountOfUnwindCodesItem.setExpanded(true);
					UNWIND_INFOItem.getChildren().add(CountOfUnwindCodesItem);


					//0x03	UBYTE:4	FrameRegister
					name	= "FrameRegister";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= UBYTE;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vb		= data[offset+size-1];
					analysis	= "";
					if((byte)((vb&0x0f))!=0){
						analysis	+= "number_of_the_nonvolatile_register="+getRegistryName((int)(vb&0x0f));
					}else{
						analysis	+= "no frame pointer used.";
					}
					notes		= UNWIND_INFOFrameRegisterNotes;
					beforesize	= size;

					WinPE32TreeTableRecord FrameRegister				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> FrameRegisterItem	= new TreeItem<>(FrameRegister);
//					FrameRegisterItem.setExpanded(true);
					UNWIND_INFOItem.getChildren().add(FrameRegisterItem);


					//0x03	UBYTE:4	FrameRegisterOffsetScaled
					name	= "FrameRegisterOffsetScaled";
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					vb		= data[offset+size-1];
					vb		= (byte)((vb&0xf0)>>4);
					analysis	= "";
					analysis	+= (byte)vb;
					notes		= UNWIND_INFOFrameRegisterOffsetScaledNotes;

					WinPE32TreeTableRecord FrameRegisterOffsetScaled				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> FrameRegisterOffsetScaledItem	= new TreeItem<>(FrameRegisterOffsetScaled);
//					FrameRegisterOffsetScaledItem.setExpanded(true);
					UNWIND_INFOItem.getChildren().add(FrameRegisterOffsetScaledItem);


					rawAddr		+= beforesize;
					raw			= rawAddr;
					rva			+= beforesize;
					offset		+= beforesize;

					//UNWIND_CODE
					makeUnwindCode(UNWIND_INFOItem, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), count_of_unwind_codes);

					if((count_of_unwind_codes%2)!=0){
						size	= USHORT*(count_of_unwind_codes+1);
					}else{
						size	= USHORT*count_of_unwind_codes;
					}
					beforesize	= size;


					if((flag&UNW_FLAG_CHAININFO)==0 && ((flag&UNW_FLAG_EHANDLER)!=0 || (flag&UNW_FLAG_UHANDLER)!=0)){

						rawAddr		+= beforesize;
						raw			= rawAddr;
						rva			+= beforesize;
						offset		+= beforesize;

						//Exception_Handler
						makeExceptionHandler(UNWIND_INFOItem, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase());

					}else if((flag&UNW_FLAG_CHAININFO)!=0){

						rawAddr		+= beforesize;
						raw			= rawAddr;
						rva			+= beforesize;
						offset		+= beforesize;

						//Chained_Unwind_Info
						makeChainedUnwindInfo(UNWIND_INFOItem, String.format("%08X", rva).toUpperCase(), String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase());

					}

				}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only


				}

				break;
			}
		}
	}

	private void makeUnwindCode(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, String strOffset, int count_of_unwind_codes) {

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		byte vb			= 0;
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= getStringToInt(strOffset, false);
		int baseOffset	= 0;

		//カウント
		int count		= 0;
		int sizeCount	= 0;

		//保存用
		byte offset_in_prolog		= 0;
		byte unwind_operation_code	= 0;
		int operation_info			= 0;
		int slot_1					= 0;
		int slot_2					= 0;
		int slot_1_2				= 0;
		String strTmp				= "";


		if(targetPlatform.equals("8664") || 	//x64
		   targetPlatform.equals("0200")){	//Intel Itanium processor family

			//開始アドレス設定
			rva			= getStringToInt(strRVAAddr, false);
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			offset		= 0;

			while(count<count_of_unwind_codes){

				rawAddr		+= beforesize;
				raw			= rawAddr;
				rva			+= beforesize;
				offset		= 0;
				size		= 0;
				sizeCount	= 0;
				beforesize	= 0;

				//初期化
				offset_in_prolog		= 0;
				unwind_operation_code	= 0;
				operation_info			= 0;
				slot_1					= 0;
				slot_2					= 0;
				slot_1_2				= 0;
				strTmp					= "";

				//データ取得
				data		= getBintableBytes(rawAddr, USHORT*3);	//max 3 nodes


				//0x00	USHORT	UnwindCode[]
				name	= "UnwindCode";
				size	= 0;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				notes		= UNWIND_CODENotes;
				beforesize	= 0;
				baseOffset	= offset;

				WinPE32TreeTableRecord UnwindCode				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", startOffset+count*USHORT).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> UnwindCodeItem	= new TreeItem<>(UnwindCode);
//				UnwindCodeItem.setExpanded(true);
				item.getChildren().add(UnwindCodeItem);


				//0x00	UBYTE	OffsetInProlog
				name	= "OffsetInProlog";
				size	= UBYTE;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vb		= data[offset+size-1];
				offset_in_prolog = (byte)(vb&0xff);
				analysis	= "";
				analysis	+= "0x"+String.format("%02X", offset_in_prolog).toUpperCase();
				notes		= UNWIND_CODEOffsetInPrologNotes;
				beforesize	= size;
				sizeCount	+= size;

				WinPE32TreeTableRecord OffsetInProlog				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> OffsetInPrologItem	= new TreeItem<>(OffsetInProlog);
//				OffsetInPrologItem.setExpanded(true);
				UnwindCodeItem.getChildren().add(OffsetInPrologItem);


				//0x01	UBYTE:4	UnwindOperationCode
				name	= "UnwindOperationCode";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				rva		+= beforesize;
				offset	+= beforesize;
				size	= UBYTE;
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vb		= data[offset+size-1];
				unwind_operation_code	= (byte)(vb&0x0f);
				analysis	= "";
				if(unwind_operation_code==UWOP_PUSH_NONVOL){
					analysis	+= "UWOP_PUSH_NONVOL(0)";
				}else if(unwind_operation_code==UWOP_ALLOC_LARGE){
					analysis	+= "UWOP_ALLOC_LARGE(1)";
				}else if(unwind_operation_code==UWOP_ALLOC_SMALL){
					analysis	+= "UWOP_ALLOC_SMALL(2)";
				}else if(unwind_operation_code==UWOP_SET_FPREG){
					analysis	+= "UWOP_SET_FPREG(3)";
				}else if(unwind_operation_code==UWOP_SAVE_NONVOL){
					analysis	+= "UWOP_SAVE_NONVOL(4)";
				}else if(unwind_operation_code==UWOP_SAVE_NONVOL_FAR){
					analysis	+= "UWOP_SAVE_NONVOL_FAR(5)";
				}else if(unwind_operation_code==UWOP_SAVE_XMM128){
					analysis	+= "UWOP_SAVE_XMM128(8)";
				}else if(unwind_operation_code==UWOP_SAVE_XMM128_FAR){
					analysis	+= "UWOP_SAVE_XMM128_FAR(9)";
				}else if(unwind_operation_code==UWOP_PUSH_MACHFRAME){
					analysis	+= "UWOP_PUSH_MACHFRAME(10)";
				}
				notes		= UNWIND_CODEUnwindOperationCodeNotes;
				beforesize	= size;
				sizeCount	+= size;

				WinPE32TreeTableRecord UnwindOperationCode					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> UnwindOperationCodeItem	= new TreeItem<>(UnwindOperationCode);
//				UnwindOperationCodeItem.setExpanded(true);
				UnwindCodeItem.getChildren().add(UnwindOperationCodeItem);


				//0x01	UBYTE:4	OperationInfo
				name	= "OperationInfo";
				value	= "";
				for(int i=offset+size-1; i>=offset; i--){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				vb		= data[offset+size-1];
				operation_info	= (int)((vb&0xf0)>>4);
				analysis	= "";
				if(unwind_operation_code==UWOP_PUSH_NONVOL){
					analysis	+= getRegistryName((int)(operation_info));
				}else if(unwind_operation_code==UWOP_ALLOC_LARGE){
					analysis	+= operation_info;
				}else if(unwind_operation_code==UWOP_ALLOC_SMALL){
					analysis	+= "operation_info*8+8="+operation_info+"*8+8="+(int)(operation_info*8+8)+" bytes";
				}else if(unwind_operation_code==UWOP_SET_FPREG){
					analysis	+= "the operation info field is reserved and shouldn't be used.";
				}else if(unwind_operation_code==UWOP_SAVE_NONVOL){
					analysis	+= getRegistryName((int)(operation_info));
				}else if(unwind_operation_code==UWOP_SAVE_NONVOL_FAR){
					analysis	+= getRegistryName((int)(operation_info));
				}else if(unwind_operation_code==UWOP_SAVE_XMM128){
					analysis	+= getXMMRegistryName((int)(operation_info));
				}else if(unwind_operation_code==UWOP_SAVE_XMM128_FAR){
					analysis	+= getXMMRegistryName((int)(operation_info));
				}else if(unwind_operation_code==UWOP_PUSH_MACHFRAME){
					if(operation_info==0){
						analysis	+= "a value of 0, indicates hardware has pushed a frame such as this on the stack.\n";
						analysis	+= "RSP+32: SS"+"\n";
						analysis	+= "RSP+24: Old RSP"+"\n";
						analysis	+= "RSP+16: ELFAGS"+"\n";
						analysis	+= "RSP+8 : CS"+"\n";
						analysis	+= "RSP   : RIP"+"\n";
					}else if(operation_info==1){
						analysis	+= "a value of 1, indicates hardware has pushed a frame such as this on the stack.\n";
						analysis	+= "RSP+40: SS"+"\n";
						analysis	+= "RSP+32: Old RSP"+"\n";
						analysis	+= "RSP+24: EFLAGS"+"\n";
						analysis	+= "RSP+16: CS"+"\n";
						analysis	+= "RSP+8 : RIP"+"\n";
						analysis	+= "RSP   : Error Code"+"\n";
					}
				}
				notes		= UNWIND_CODEOperationInfoNotes;

				WinPE32TreeTableRecord OperationInfo				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> OperationInfoItem	= new TreeItem<>(OperationInfo);
//				OperationInfoItem.setExpanded(true);
				UnwindCodeItem.getChildren().add(OperationInfoItem);


				count++;


				if(unwind_operation_code==UWOP_PUSH_NONVOL){

					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_PUSH_NONVOL "+getRegistryName((int)(operation_info));
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

				}else if(unwind_operation_code==UWOP_ALLOC_LARGE){
					if(operation_info==0){

						//0x02	USHORT	Slot1
						name	= "Slot1";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						rva		+= beforesize;
						offset	+= beforesize;
						size	= USHORT;
						value	= "";
						for(int i=offset+size-1; i>=offset; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						v			= getStringToInt(value, false);
						slot_1		= v;
						analysis	= "";
						analysis	+= slot_1;
						notes		= UNWIND_CODESlot1Notes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord Slot1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> Slot1Item	= new TreeItem<>(Slot1);
//						Slot1Item.setExpanded(true);
						UnwindCodeItem.getChildren().add(Slot1Item);


						strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_ALLOC_LARGE "+slot_1;
						UnwindCode.setAnalysis(strTmp);
						UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

						count++;

					}else if(operation_info==1){

						//0x02	USHORT	Slot1_2
						name	= "Slot1_2";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						rva		+= beforesize;
						offset	+= beforesize;
						size	= USHORT*2;
						value	= "";
						for(int i=offset+size-1; i>=offset; i--){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						v			= getStringToInt(value, false);
						slot_1_2		= v;
						analysis	= "";
						analysis	+= slot_1_2;
						notes		= UNWIND_CODESlot1_2Notes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord Slot1_2				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> Slot1_2Item	= new TreeItem<>(Slot1_2);
//						Slot1_2Item.setExpanded(true);
						UnwindCodeItem.getChildren().add(Slot1_2Item);


						strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_ALLOC_LARGE "+slot_1_2;
						UnwindCode.setAnalysis(strTmp);
						UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

						count	+= 2;

					}
				}else if(unwind_operation_code==UWOP_ALLOC_SMALL){

					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_ALLOC_SMALL "+(int)(operation_info*8+8);
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

				}else if(unwind_operation_code==UWOP_SET_FPREG){

					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_SET_FPREG";
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

				}else if(unwind_operation_code==UWOP_SAVE_NONVOL){

					//0x02	USHORT	Slot1
					name	= "Slot1";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= USHORT;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					v			= getStringToInt(value, false);
					slot_1		= v;
					analysis	= "";
					analysis	+= "Slot1*8=0x"+String.format("%04X", slot_1).toUpperCase()+"*8=0x"+String.format("%04X", slot_1*8).toUpperCase();
					notes		= UNWIND_CODESlot1Notes;
					beforesize	= size;
					sizeCount	+= size;

					WinPE32TreeTableRecord Slot1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> Slot1Item	= new TreeItem<>(Slot1);
//					Slot1Item.setExpanded(true);
					UnwindCodeItem.getChildren().add(Slot1Item);


					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_SAVE_NONVOL "+getRegistryName((int)(operation_info))+" ["+"0x"+String.format("%04X", slot_1*8).toUpperCase()+"]";
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

					count++;

				}else if(unwind_operation_code==UWOP_SAVE_NONVOL_FAR){

					//0x02	USHORT	Slot1_2
					name	= "Slot1_2";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= USHORT*2;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					v			= getStringToInt(value, false);
					slot_1_2	= v;
					analysis	= "";
					analysis	+= "0x"+String.format("%08X", slot_1_2).toUpperCase();
					notes		= UNWIND_CODESlot1_2Notes;
					beforesize	= size;
					sizeCount	+= size;

					WinPE32TreeTableRecord Slot1_2				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> Slot1_2Item	= new TreeItem<>(Slot1_2);
//					Slot1_2Item.setExpanded(true);
					UnwindCodeItem.getChildren().add(Slot1_2Item);


					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_SAVE_NONVOL_FAR "+getRegistryName((int)(operation_info))+" ["+"0x"+String.format("%08X", slot_1_2).toUpperCase()+"]";
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

					count	+= 2;

				}else if(unwind_operation_code==UWOP_SAVE_XMM128){

					//0x02	USHORT	Slot1
					name	= "Slot1";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= USHORT;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					v			= getStringToInt(value, false);
					slot_1		= v;
					analysis	= "";
					analysis	+= "Slot1*16=0x"+String.format("%04X", slot_1*16).toUpperCase();
					notes		= UNWIND_CODESlot1Notes;
					beforesize	= size;
					sizeCount	+= size;

					WinPE32TreeTableRecord Slot1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> Slot1Item	= new TreeItem<>(Slot1);
//					Slot1Item.setExpanded(true);
					UnwindCodeItem.getChildren().add(Slot1Item);


					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_SAVE_XMM128 "+getXMMRegistryName((int)(operation_info))+" ["+"0x"+String.format("%04X", slot_1*16).toUpperCase()+"]";
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

					count++;

				}else if(unwind_operation_code==UWOP_SAVE_XMM128_FAR){

					//0x02	USHORT	Slot1_2
					name	= "Slot1_2";
					rawAddr	+= beforesize;
					raw		= rawAddr;
					rva		+= beforesize;
					offset	+= beforesize;
					size	= USHORT*2;
					value	= "";
					for(int i=offset+size-1; i>=offset; i--){
						value	+= String.format("%02X", data[i]).toUpperCase();
					}
					v			= getStringToInt(value, false);
					slot_1_2	= v;
					analysis	= "";
					analysis	+= "0x"+String.format("%08X", slot_1_2).toUpperCase();
					notes		= UNWIND_CODESlot1_2Notes;
					beforesize	= size;
					sizeCount	+= size;

					WinPE32TreeTableRecord Slot1_2				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
					TreeItem<WinPE32TreeTableRecord> Slot1_2Item	= new TreeItem<>(Slot1_2);
//					Slot1_2Item.setExpanded(true);
					UnwindCodeItem.getChildren().add(Slot1_2Item);


					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_SAVE_XMM128_FAR "+getXMMRegistryName((int)(operation_info))+" ["+"0x"+String.format("%08X", slot_1_2).toUpperCase()+"]";
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

					count	+= 2;

				}else if(unwind_operation_code==UWOP_PUSH_MACHFRAME){

					strTmp	= "0x"+String.format("%02X", offset_in_prolog).toUpperCase()+": UWOP_PUSH_MACHFRAME";
					UnwindCode.setAnalysis(strTmp);
					UnwindCode.setName(UnwindCode.getName()+": "+strTmp);

				}


				//サイズ設定
				UnwindCode.setSize(String.format("%08X", sizeCount).toUpperCase());

			}

		}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only


		}
	}

	private void makeExceptionHandler(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, String strOffset) {

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		byte vb			= 0;
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int baseOffset	= 0;


		if(targetPlatform.equals("8664") || 	//x64
		   targetPlatform.equals("0200")){	//Intel Itanium processor family

			//開始アドレス設定
			rva			= getStringToInt(strRVAAddr, false);
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			offset		= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, ULONG*2);


			//0x04	USHORT	Exception_Handler[]
			name	= "Exception_Handler";
			size	= ULONG*2;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= Exception_HandlerNotes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord Exception_Handler				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), strOffset, String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> Exception_HandlerItem	= new TreeItem<>(Exception_Handler);
//			Exception_HandlerItem.setExpanded(true);
			item.getChildren().add(Exception_HandlerItem);


			//0x00	ULONG	AddressOfExceptionHandler
			name	= "AddressOfExceptionHandler";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	= "AddressOfExceptionHandler=0x"+String.format("%08X", v).toUpperCase();
			notes		= Exception_HandlerAddressOfExceptionHandlerNotes;
			beforesize	= size;

			WinPE32TreeTableRecord AddressOfExceptionHandler				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> AddressOfExceptionHandlerItem	= new TreeItem<>(AddressOfExceptionHandler);
//			AddressOfExceptionHandlerItem.setExpanded(true);
			Exception_HandlerItem.getChildren().add(AddressOfExceptionHandlerItem);


			//0x04	variable	LanguageSpecificHandlerData
			name	= "LanguageSpecificHandlerData";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= Exception_HandlerLanguageSpecificHandlerDataNotes;
			beforesize	= size;

			WinPE32TreeTableRecord LanguageSpecificHandlerData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> LanguageSpecificHandlerDataItem	= new TreeItem<>(LanguageSpecificHandlerData);
//			LanguageSpecificHandlerDataItem.setExpanded(true);
			Exception_HandlerItem.getChildren().add(LanguageSpecificHandlerDataItem);

		}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only


		}
	}

	private void makeChainedUnwindInfo(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr, String strOffset) {

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int baseOffset	= 0;

		//保存用
		String strTmp	= "";


		if(targetPlatform.equals("8664") || 	//x64
		   targetPlatform.equals("0200")){	//Intel Itanium processor family

			//開始アドレス設定
			rva			= getStringToInt(strRVAAddr, false);
			rawAddr		= getStringToInt(strRawAddr, false);
			raw			= rawAddr;
			offset		= 0;

			//データ取得
			data		= getBintableBytes(rawAddr, ULONG*3);


			//0x04	USHORT	ChainedUnwindInfo
			name	= "ChainedUnwindInfo";
			size	= ULONG*3;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			analysis	= "";
			notes		= Chained_Unwind_InfoNotes;
			beforesize	= 0;
			baseOffset	= offset;

			WinPE32TreeTableRecord ChainedUnwindInfo				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), strOffset, String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> ChainedUnwindInfoItem	= new TreeItem<>(ChainedUnwindInfo);
//			ChainedUnwindInfoItem.setExpanded(true);
			item.getChildren().add(ChainedUnwindInfoItem);


			//0x00	ULONG	FunctionStartAddress
			name	= "FunctionStartAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "FunctionStartAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= Chained_Unwind_InfoFunctionStartAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord FunctionStartAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FunctionStartAddressItem	= new TreeItem<>(FunctionStartAddress);
//			FunctionStartAddressItem.setExpanded(true);
			ChainedUnwindInfoItem.getChildren().add(FunctionStartAddressItem);

			strTmp	= "";
			strTmp	+= ":"+"FunctionStartAddress=0x"+String.format("%08X", v).toUpperCase();


			//0x04	ULONG	FunctionEndAddress
			name	= "FunctionEndAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "FunctionEndAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= Chained_Unwind_InfoFunctionEndAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord FunctionEndAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> FunctionEndAddressItem	= new TreeItem<>(FunctionEndAddress);
//			FunctionEndAddressItem.setExpanded(true);
			ChainedUnwindInfoItem.getChildren().add(FunctionEndAddressItem);

			strTmp	+= ", "+"FunctionEndAddress=0x"+String.format("%08X", v).toUpperCase();


			//0x08	ULONG	UnwindInfoAddress
			name	= "UnwindInfoAddress";
			rawAddr	+= beforesize;
			raw		= rawAddr;
			rva		+= beforesize;
			offset	+= beforesize;
			size	= ULONG;
			value	= "";
			for(int i=offset+size-1; i>=offset; i--){
				value	+= String.format("%02X", data[i]).toUpperCase();
			}
			v			= getStringToInt(value, false);
			analysis	= "";
			analysis	+= "UnwindInfoAddress=0x"+String.format("%08X", v).toUpperCase();
			notes		= Chained_Unwind_InfoUnwindInfoAddressNotes;
			beforesize	= size;

			WinPE32TreeTableRecord UnwindInfoAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
			TreeItem<WinPE32TreeTableRecord> UnwindInfoAddressItem	= new TreeItem<>(UnwindInfoAddress);
//			UnwindInfoAddressItem.setExpanded(true);
			ChainedUnwindInfoItem.getChildren().add(UnwindInfoAddressItem);

			strTmp	+= ", "+"UnwindInfoAddress=0x"+String.format("%08X", v).toUpperCase();
			ChainedUnwindInfo.setName(ChainedUnwindInfo.getName()+strTmp);


			//UNWIND_INFO
			makeUnwindInfo(UnwindInfoAddressItem, String.format("%08X", v).toUpperCase());

		}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only


		}
	}

	private String getRegistryName(int ordinal) {

		String regName	= "";

		if(targetPlatform.equals("8664") || 	//x64
		   targetPlatform.equals("0200")){	//Intel Itanium processor family

			switch(ordinal){
			case 0:
				regName	+= "RAX";
				break;
			case 1:
				regName	+= "RCX";
				break;
			case 2:
				regName	+= "RDX";
				break;
			case 3:
				regName	+= "RBX";
				break;
			case 4:
				regName	+= "RSP";
				break;
			case 5:
				regName	+= "RBP";
				break;
			case 6:
				regName	+= "RSI";
				break;
			case 7:
				regName	+= "RDI";
				break;
			case 8:
				regName	+= "R8";
				break;
			case 9:
				regName	+= "R9";
				break;
			case 10:
				regName	+= "R10";
				break;
			case 11:
				regName	+= "R11";
				break;
			case 12:
				regName	+= "R12";
				break;
			case 13:
				regName	+= "R13";
				break;
			case 14:
				regName	+= "R14";
				break;
			case 15:
				regName	+= "R15";
				break;
			default:
				regName	+= ordinal;
				break;
			}

		}else if(targetPlatform.equals("01C4")){	//ARMv7 (or higher) Thumb mode only

		}

		return regName;
	}

	private String getXMMRegistryName(int ordinal) {

		String regName	= "";

		if(targetPlatform.equals("8664") || 	//x64
		   targetPlatform.equals("0200")){	//Intel Itanium processor family

			switch(ordinal){
			case 0:
				regName	+= "XMM0";
				break;
			case 1:
				regName	+= "XMM1";
				break;
			case 2:
				regName	+= "XMM2";
				break;
			case 3:
				regName	+= "XMM3";
				break;
			case 4:
				regName	+= "XMM4";
				break;
			case 5:
				regName	+= "XMM5";
				break;
			case 6:
				regName	+= "XMM6";
				break;
			case 7:
				regName	+= "XMM7";
				break;
			case 8:
				regName	+= "XMM8";
				break;
			case 9:
				regName	+= "XMM9";
				break;
			case 10:
				regName	+= "XMM10";
				break;
			case 11:
				regName	+= "XMM11";
				break;
			case 12:
				regName	+= "XMM12";
				break;
			case 13:
				regName	+= "XMM13";
				break;
			case 14:
				regName	+= "XMM14";
				break;
			case 15:
				regName	+= "XMM15";
				break;
			default:
				regName	+= ordinal;
				break;
			}

		}

		return regName;
	}

	private void makeAttributeCertificateEntry(TreeItem<WinPE32TreeTableRecord> item) {

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//カウント
		int count = 0;
		int sizeCount	= 0;

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_SECURITY_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_SECURITY_RVA_SIZE!=0) {

			//残りデータはあるか？
			if(!remainingDataRawAddr.equals("00000000") && reaminingDataRawSize!=0){

				//残りデータにデータがあれば作る
				if(getStringToInt(IMAGE_DIRECTORY_ENTRY_SECURITY_RVA, false)>=getStringToInt(remainingDataRawAddr, false) &&
				   getStringToInt(IMAGE_DIRECTORY_ENTRY_SECURITY_RVA, false)+IMAGE_DIRECTORY_ENTRY_SECURITY_RVA_SIZE <= getStringToInt(remainingDataRawAddr, false)+reaminingDataRawSize){

//					System.out.println(remainingDataRawAddr);
//					System.out.println(reaminingDataRawSize);

					//Raw取得(RemainingData)
					IMAGE_DIRECTORY_ENTRY_SECURITY_RAW	= IMAGE_DIRECTORY_ENTRY_SECURITY_RVA;

					//残りデータ取得
					data		= getBintableBytes(getStringToInt(remainingDataRawAddr, false), reaminingDataRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_SECURITY_RAW, false);

					//データオフセット設定
					offset		= rawAddr - getStringToInt(remainingDataRawAddr, false);
					startOffset	= offset;
					beforesize	= 0;


					while(sizeCount<IMAGE_DIRECTORY_ENTRY_SECURITY_RVA_SIZE){

						//ATTRIBUTE_CERTIFICATE_ENTRY
						name		= "ATTRIBUTE_CERTIFICATE_ENTRY"+"["+count+"]";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						size		= 0;
						value		= "";
						analysis	= "Data=REMAINING_DATA";
						notes		= ATTRIBUTE_CERTIFICATE_ENTRYNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord ATTRIBUTE_CERTIFICATE_ENTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> ATTRIBUTE_CERTIFICATE_ENTRYItem 	= new TreeItem<>(ATTRIBUTE_CERTIFICATE_ENTRY);
//						ATTRIBUTE_CERTIFICATE_ENTRYItem.setExpanded(true);
						item.getChildren().add(ATTRIBUTE_CERTIFICATE_ENTRYItem);


						//0x00	DWORD	dwLength
						name	= "dwLength";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+" bytes";
						notes		= ATTRIBUTE_CERTIFICATE_ENTRYdwLengthNotes;
						beforesize	= size;

						WinPE32TreeTableRecord dwLength					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> dwLengthItem	= new TreeItem<>(dwLength);
//						dwLengthItem.setExpanded(true);
						ATTRIBUTE_CERTIFICATE_ENTRYItem.getChildren().add(dwLengthItem);

						//サイズ更新
						ATTRIBUTE_CERTIFICATE_ENTRY.setSize(value);


						//0x04	WORD	wRevision
						name	= "wRevision";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						if(value.equals("0100")){
							analysis	= "WIN_CERT_REVISION_1_0(0x0100)";
						}else if(value.equals("0200")){
							analysis	= "WIN_CERT_REVISION_2_0(0x0200)";
						}
						notes		= ATTRIBUTE_CERTIFICATE_ENTRYwRevisionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord wRevision				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> wRevisionItem	= new TreeItem<>(wRevision);
//						wRevisionItem.setExpanded(true);
						ATTRIBUTE_CERTIFICATE_ENTRYItem.getChildren().add(wRevisionItem);


						//0x06	WORD	wCertificateType
						name	= "wCertificateType";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						if(value.equals("0001")){
							analysis	= "WIN_CERT_TYPE_X509(0x0001)";
						}else if(value.equals("0002")){
							analysis	= "WIN_CERT_TYPE_PKCS_SIGNED_DATA(0x0002)";
						}else if(value.equals("0003")){
							analysis	= "WIN_CERT_TYPE_RESERVED_1(0x0003)";
						}else if(value.equals("0004")){
							analysis	= "WIN_CERT_TYPE_TS_STACK_SIGNED(0x0004)";
						}
						notes		= ATTRIBUTE_CERTIFICATE_ENTRYwCertificateTypeNotes;
						beforesize	= size;

						WinPE32TreeTableRecord wCertificateType					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> wCertificateTypeItem	= new TreeItem<>(wCertificateType);
//						wCertificateTypeItem.setExpanded(true);
						ATTRIBUTE_CERTIFICATE_ENTRYItem.getChildren().add(wCertificateTypeItem);


						//0x08	variable	bCertificate
						name	= "bCertificate";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						size	= getStringToInt(ATTRIBUTE_CERTIFICATE_ENTRY.getSize(), false)-(DWORD+WORD*2);
						value	= "";
						analysis	= "";
						notes		= ATTRIBUTE_CERTIFICATE_ENTRYbCertificateNotes;
						beforesize	= size;

						WinPE32TreeTableRecord bCertificate					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> bCertificateItem	= new TreeItem<>(bCertificate);
//						bCertificateItem.setExpanded(true);
						ATTRIBUTE_CERTIFICATE_ENTRYItem.getChildren().add(bCertificateItem);


						//サイズ加算
						sizeCount	+= getStringToInt(ATTRIBUTE_CERTIFICATE_ENTRY.getSize(), false);

					}
				}
			}
		}
	}

	private void makeImageBaseRelocation(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_BASERELOC_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";
		int virtualaddress	= 0;
		int blocksize	= 0;

		//カウント
		int count		= 0;
		int sizeCount	= 0;

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		String strTmp	= "";
		int raw_v		= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA, IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_BASERELOC_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;


					while(sizeCount<IMAGE_DIRECTORY_ENTRY_BASERELOC_RVA_SIZE){

						//IMAGE_BASE_RELOCATION
						name		= "IMAGE_BASE_RELOCATION"+"["+count+"]";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= 0;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_BASE_RELOCATIONNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_BASE_RELOCATION				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_BASE_RELOCATIONItem 	= new TreeItem<>(IMAGE_BASE_RELOCATION);
//						IMAGE_BASE_RELOCATIONItem.setExpanded(true);
						item.getChildren().add(IMAGE_BASE_RELOCATIONItem);


						//0x00	DWORD	VirtualAddress
						name	= "VirtualAddress";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						virtualaddress	= v;
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x"+strTmp;
						}
						notes		= BASE_RELOCATION_BLOCKVirtualAddressNotes;
						beforesize	= size;

						//サイズ加算
						sizeCount	+= DWORD;

						WinPE32TreeTableRecord VirtualAddress				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> VirtualAddressItem	= new TreeItem<>(VirtualAddress);
//						VirtualAddressItem.setExpanded(true);
						IMAGE_BASE_RELOCATIONItem.getChildren().add(VirtualAddressItem);

						strTmp	= "";
						raw_v	= 0;


						//0x04	DWORD	SizeOfBlock
						name	= "SizeOfBlock";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= Integer.toString(v)+" bytes";
						notes		= BASE_RELOCATION_BLOCKSizeOfBlockNotes;
						beforesize	= size;
						blocksize	= v;

						//サイズ加算
						sizeCount	+= DWORD;

						WinPE32TreeTableRecord SizeOfBlock					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SizeOfBlockItem	= new TreeItem<>(SizeOfBlock);
//						SizeOfBlockItem.setExpanded(true);
						IMAGE_BASE_RELOCATIONItem.getChildren().add(SizeOfBlockItem);

						//IMAGE_BASE_RELOCATIONサイズ更新
						IMAGE_BASE_RELOCATION.setSize(String.format("%08X", blocksize).toUpperCase());


						//TypeOffset
						name		= "TypeOffset";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= blocksize-DWORD*2;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= BASE_RELOCATION_BLOCKTypeOffsetNotes;
						beforesize	= 0;

						WinPE32TreeTableRecord TypeOffset				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> TypeOffsetItem 	= new TreeItem<>(TypeOffset);
//						TypeOffsetItem.setExpanded(true);
						IMAGE_BASE_RELOCATIONItem.getChildren().add(TypeOffsetItem);

						for(int s=0;s*WORD<blocksize-DWORD*2;s++){

							//WORD	TypeOffsetRecord
							name	= "TypeOffset"+"["+s+"]";
							rawAddr	+= beforesize;
							raw		= rawAddr;
							offset	+= beforesize;
							rva		= startSectionRVA + offset;
							size	= WORD;
							value	= "";
							for(int i=offset+size-1; i>=offset; i-- ){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							analysis	= "";
							String t	= value.substring(0, 1);
							String o	= "0"+value.substring(1, 4);

							if(t.equals("0")){
								analysis	= "Type=IMAGE_REL_BASED_ABSOLUTE(0x0)\n";
							}else if(t.equals("1")){
								analysis	= "Type=IMAGE_REL_BASED_HIGH(0x1)\n";
							}else if(t.equals("2")){
								analysis	= "Type=IMAGE_REL_BASED_LOW(0x2)\n";
							}else if(t.equals("3")){
								analysis	= "Type=IMAGE_REL_BASED_HIGHLOW(0x3)\n";
							}else if(t.equals("4")){
								analysis	= "Type=IMAGE_REL_BASED_HIGHADJ(0x4)\n";
							}else if(t.equals("5")){
								analysis	= "Type=IMAGE_REL_BASED_MIPS_JMPADDR(0x5), IMAGE_REL_BASED_ARM_MOV32A(0x5)\n";
							}else if(t.equals("7")){
								analysis	= "Type=IMAGE_REL_BASED_ARM_MOV32T(0x7)\n";
							}else if(t.equals("9")){
								analysis	= "Type=IMAGE_REL_BASED_MIPS_JMPADDR16(0x9)\n";
							}else if(t.equals("A")){
								analysis	= "Type=IMAGE_REL_BASED_DIR64(0xA)\n";
							}
							v			= getStringToInt(o, false);
							analysis	+= "Offset=0x"+String.format("%03X", v).toUpperCase()+"\n";
							analysis	+= "VirtualAddress+Offset=0x"+String.format("%08X", virtualaddress+v).toUpperCase();
							notes		= BASE_RELOCATION_BLOCKTypeOffsetNotes;
							beforesize	= size;

							//サイズ加算
							sizeCount	+= WORD;

							WinPE32TreeTableRecord TypeOffsetRecord					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
							TreeItem<WinPE32TreeTableRecord> TypeOffsetRecordItem	= new TreeItem<>(TypeOffsetRecord);
//							TypeOffsetRecordItem.setExpanded(true);
							TypeOffsetItem.getChildren().add(TypeOffsetRecordItem);

						}

						//カウント
						count++;
					}
				}
			}
		}
	}

	private void makeImageDebugDirectoty(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_DEBUG_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_DEBUG_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		//カウント
		int sizeCount	= 0;
		int count		= 0;

		//
		int debugDataSize	= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_DEBUG_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_DEBUG_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_DEBUG_RVA, IMAGE_DIRECTORY_ENTRY_DEBUG_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_DEBUG_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;

					sizeCount	= 0;


					while(sizeCount<IMAGE_DIRECTORY_ENTRY_DEBUG_RVA_SIZE){
						//IMAGE_DEBUG_DIRECTRY
						name		= "IMAGE_DEBUG_DIRECTRY["+count+"]";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= IMAGE_DEBUG_DIRECTRY_SIZE;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_DEBUG_DIRECTRYNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_DEBUG_DIRECTRY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_DEBUG_DIRECTRYItem 	= new TreeItem<>(IMAGE_DEBUG_DIRECTRY);
//						IMAGE_DEBUG_DIRECTRYItem.setExpanded(true);
						item.getChildren().add(IMAGE_DEBUG_DIRECTRYItem);


						//0x00	DWORD	Characteristics
						name	= "Characteristics";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= DEBUG_DIRECTRY_ENTRYCharacteristicsNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//						CharacteristicsItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(CharacteristicsItem);


						//0x04	DWORD	TimeDateStamp
						name	= "TimeDateStamp";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						Date date 	= new Date(Long.parseLong(value, 16)*1000);
						analysis	= date.toString();
						notes		= DEBUG_DIRECTRY_ENTRYTimeDateStampNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord TimeDateStamp					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> TimeDateStampItem	= new TreeItem<>(TimeDateStamp);
//						TimeDateStampItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(TimeDateStampItem);


						//0x08	WORD	MajorVersion
						name	= "MajorVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= DEBUG_DIRECTRY_ENTRYMajorVersionNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord MajorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MajorVersionItem	= new TreeItem<>(MajorVersion);
//						MajorVersionItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(MajorVersionItem);


						//0x0A	WORD	MinorVersion
						name	= "MinorVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= DEBUG_DIRECTRY_ENTRYMinorVersionNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord MinorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MinorVersionItem	= new TreeItem<>(MinorVersion);
//						MinorVersionItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(MinorVersionItem);


						//0x0C	DWORD	Type
						name	= "Type";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						if(value.equals("00000000")){
							analysis	= "IMAGE_DEBUG_TYPE_UNKNOWN(0x00000000)";
						}else if(value.equals("00000001")){
							analysis	= "IMAGE_DEBUG_TYPE_COFF(0x00000001)";
						}else if(value.equals("00000002")){
							analysis	= "IMAGE_DEBUG_TYPE_CODEVIEW(0x00000002)";
						}else if(value.equals("00000003")){
							analysis	= "IMAGE_DEBUG_TYPE_FPO(0x00000003)";
						}else if(value.equals("00000004")){
							analysis	= "IMAGE_DEBUG_TYPE_MISC(0x00000004)";
						}else if(value.equals("00000005")){
							analysis	= "IMAGE_DEBUG_TYPE_EXCEPTION(0x00000005)";
						}else if(value.equals("00000006")){
							analysis	= "IMAGE_DEBUG_TYPE_FIXUP(0x00000006)";
						}else if(value.equals("00000007")){
							analysis	= "IMAGE_DEBUG_TYPE_OMAP_TO_SRC(0x00000007)";
						}else if(value.equals("00000008")){
							analysis	= "IMAGE_DEBUG_TYPE_OMAP_FROM_SRC(0x00000008)";
						}else if(value.equals("00000009")){
							analysis	= "IMAGE_DEBUG_TYPE_BORLAND(0x00000009)";
						}else if(value.equals("0000000A")){
							analysis	= "IMAGE_DEBUG_TYPE_RESERVED10(0x0000000A)";
						}else if(value.equals("0000000B")){
							analysis	= "IMAGE_DEBUG_TYPE_CLSID(0x0000000B)";
						}else if(value.equals("00000010")){
							analysis	= "IMAGE_DEBUG_TYPE_REPRO(0x00000010)";
						}else if(value.equals("00000011")){
							analysis	= "Undefined(0x00000011)";
						}else if(value.equals("00000013")){
							analysis	= "Undefined(0x00000013)";
						}else if(value.equals("00000014")){
							analysis	= "IMAGE_DEBUG_TYPE_EX_DLLCHARACTERISTICS(0x00000014)";
						}
						notes		= DEBUG_DIRECTRY_ENTRYTypeNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord Type					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> TypeItem	= new TreeItem<>(Type);
//						TypeItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(TypeItem);


						//0x10	DWORD	SizeOfData
						name	= "SizeOfData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis		= "";
						v				= getStringToInt(value, false);
						debugDataSize	= v;
						analysis	= String.valueOf(debugDataSize)+" bytes";
						notes		= DEBUG_DIRECTRY_ENTRYSizeOfDataNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord SizeOfData				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SizeOfDataItem	= new TreeItem<>(SizeOfData);
//						SizeOfDataItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(SizeOfDataItem);


						//0x14	DWORD	AddressOfRawData
						name	= "AddressOfRawData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= DEBUG_DIRECTRY_ENTRYAddressOfRawDataNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord AddressOfRawData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> AddressOfRawDataItem	= new TreeItem<>(AddressOfRawData);
//						AddressOfRawDataItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(AddressOfRawDataItem);


						//0x18	DWORD	PointerToRawData
						name	= "PointerToRawData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= DEBUG_DIRECTRY_ENTRYPointerToRawDataNotes;
						beforesize	= size;
						sizeCount	+= size;

						WinPE32TreeTableRecord PointerToRawData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> PointerToRawDataItem	= new TreeItem<>(PointerToRawData);
//						PointerToRawDataItem.setExpanded(true);
						IMAGE_DEBUG_DIRECTRYItem.getChildren().add(PointerToRawDataItem);


						//DEBUG_DATA作成
						makeDebugData(PointerToRawDataItem, value, debugDataSize);

						count++;
					}

					break;
				}
			}
		}
	}

	private void makeDebugData(TreeItem<WinPE32TreeTableRecord> item, String strRawAddr, int debugDataSize) {

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;


		//どこのセクションにあるか？
		while(iterator.hasNext()){
			section	= (Section)iterator.next();

			//取得したセクションにデータがあれば作る
			if(getStringToInt(strRawAddr, false)>=section.getRawAddress() && getStringToInt(strRawAddr, false)+debugDataSize <= section.getRawAddress()+section.getRawSize()){

				//セクション情報取得
				startSectionRawAddr	= section.getRawAddress();
				sectionRawSize		= section.getRawSize();
				startSectionRVA		= section.getVirtualAddress();
				sectionRVASize		= section.getVirtualSize();
				addrDiff			= section.getDiff();

				//セクションデータ取得
				data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

				//開始アドレス設定
				rawAddr		= getStringToInt(strRawAddr, false);

				//データオフセット設定
				offset		= rawAddr - startSectionRawAddr;
				startOffset	= offset;
				beforesize	= 0;


				//DEBUG_DATA
				name		= "DEBUG_DATA";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		+= beforesize;
				rva			= startSectionRVA + offset;
				size		= debugDataSize;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
				notes		= DEBUG_DATANotes;
				beforesize	= 0;
				baseOffset	= offset;

				WinPE32TreeTableRecord DEBUG_DATA					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DEBUG_DATAItem 	= new TreeItem<>(DEBUG_DATA);
//				DEBUG_DATAItem.setExpanded(true);
				item.getChildren().add(DEBUG_DATAItem);

			}
		}
	}

	private void makeImageTlsDirectory(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_TLS_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_TLS_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_TLS_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_TLS_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_TLS_RVA, IMAGE_DIRECTORY_ENTRY_TLS_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_TLS_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;


					if(magicNumber.equals("010B")) {	//PE32

						//IMAGE_TLS_DIRECTORY
						name		= "IMAGE_TLS_DIRECTORY";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= IMAGE_TLS_DIRECTORY32_SIZE;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_TLS_DIRECTORYNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_TLS_DIRECTORY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_TLS_DIRECTORYItem 	= new TreeItem<>(IMAGE_TLS_DIRECTORY);
//						IMAGE_TLS_DIRECTORYItem.setExpanded(true);
						item.getChildren().add(IMAGE_TLS_DIRECTORYItem);


						//0x00	DWORD	StartAddressOfRawData
						name	= "StartAddressOfRawData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYStartAddressOfRawDataNotes;
						beforesize	= size;

						WinPE32TreeTableRecord StartAddressOfRawData				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> StartAddressOfRawDataItem	= new TreeItem<>(StartAddressOfRawData);
//						StartAddressOfRawDataItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(StartAddressOfRawDataItem);


						//0x04	DWORD	EndAddressOfRawData
						name	= "EndAddressOfRawData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYEndAddressOfRawDataNotes;
						beforesize	= size;

						WinPE32TreeTableRecord EndAddressOfRawData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> EndAddressOfRawDataItem	= new TreeItem<>(EndAddressOfRawData);
//						EndAddressOfRawDataItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(EndAddressOfRawDataItem);


						//0x08	DWORD	AddressOfIndex
						name	= "AddressOfIndex";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v);
						notes		= IMAGE_TLS_DIRECTORYAddressOfIndexNotes;
						beforesize	= size;

						WinPE32TreeTableRecord AddressOfIndex				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> AddressOfIndexItem	= new TreeItem<>(AddressOfIndex);
//						AddressOfIndexItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(AddressOfIndexItem);


						//0x0C	PIMAGE_TLS_CALLBACK	AddressOfCallBacks
						name	= "AddressOfCallBacks";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= PIMAGE_TLS_CALLBACK32_SIZE;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYAddressOfCallBacksNotes;
						beforesize	= size;

						WinPE32TreeTableRecord AddressOfCallBacks				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> AddressOfCallBacksItem	= new TreeItem<>(AddressOfCallBacks);
//						AddressOfCallBacksItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(AddressOfCallBacksItem);


						//0x10	DWORD	SizeOfZeroFill
						name	= "SizeOfZeroFill";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+" bytes";
						notes		= IMAGE_TLS_DIRECTORYSizeOfZeroFillNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SizeOfZeroFill				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SizeOfZeroFillItem	= new TreeItem<>(SizeOfZeroFill);
//						SizeOfZeroFillItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(SizeOfZeroFillItem);


						//0x14	DWORD	Characteristics
						name	= "Characteristics";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYCharacteristicsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//						CharacteristicsItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(CharacteristicsItem);

					}else if(magicNumber.equals("020B")){	//PE32+

						//IMAGE_TLS_DIRECTORY
						name		= "IMAGE_TLS_DIRECTORY";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= IMAGE_TLS_DIRECTORY64_SIZE;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_TLS_DIRECTORYNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_TLS_DIRECTORY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_TLS_DIRECTORYItem 	= new TreeItem<>(IMAGE_TLS_DIRECTORY);
//						IMAGE_TLS_DIRECTORYItem.setExpanded(true);
						item.getChildren().add(IMAGE_TLS_DIRECTORYItem);


						//0x00	ULONGLONG	StartAddressOfRawData
						name	= "StartAddressOfRawData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYStartAddressOfRawDataNotes;
						beforesize	= size;

						WinPE32TreeTableRecord StartAddressOfRawData				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> StartAddressOfRawDataItem	= new TreeItem<>(StartAddressOfRawData);
//						StartAddressOfRawDataItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(StartAddressOfRawDataItem);


						//0x08	ULONGLONG	EndAddressOfRawData
						name	= "EndAddressOfRawData";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYEndAddressOfRawDataNotes;
						beforesize	= size;

						WinPE32TreeTableRecord EndAddressOfRawData					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> EndAddressOfRawDataItem	= new TreeItem<>(EndAddressOfRawData);
//						EndAddressOfRawDataItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(EndAddressOfRawDataItem);


						//0x10	ULONGLONG	AddressOfIndex
						name	= "AddressOfIndex";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl);
						notes		= IMAGE_TLS_DIRECTORYAddressOfIndexNotes;
						beforesize	= size;

						WinPE32TreeTableRecord AddressOfIndex				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> AddressOfIndexItem	= new TreeItem<>(AddressOfIndex);
//						AddressOfIndexItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(AddressOfIndexItem);


						//0x18	PIMAGE_TLS_CALLBACK	AddressOfCallBacks
						name	= "AddressOfCallBacks";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= PIMAGE_TLS_CALLBACK64_SIZE;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYAddressOfCallBacksNotes;
						beforesize	= size;

						WinPE32TreeTableRecord AddressOfCallBacks				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> AddressOfCallBacksItem	= new TreeItem<>(AddressOfCallBacks);
//						AddressOfCallBacksItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(AddressOfCallBacksItem);


						//0x20	DWORD	SizeOfZeroFill
						name	= "SizeOfZeroFill";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+" bytes";
						notes		= IMAGE_TLS_DIRECTORYSizeOfZeroFillNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SizeOfZeroFill				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SizeOfZeroFillItem	= new TreeItem<>(SizeOfZeroFill);
//						SizeOfZeroFillItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(SizeOfZeroFillItem);


						//0x24	DWORD	Characteristics
						name	= "Characteristics";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_TLS_DIRECTORYCharacteristicsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//						CharacteristicsItem.setExpanded(true);
						IMAGE_TLS_DIRECTORYItem.getChildren().add(CharacteristicsItem);

					}
				}
			}
		}
	}

	private void makeImageLoadConfigDirectory(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA, IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_LOAD_CONFIG_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;


					if(magicNumber.equals("010B")) {	//PE32

						//IMAGE_LOAD_CONFIG_DIRECTORY
						name		= "IMAGE_LOAD_CONFIG_DIRECTORY";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= IMAGE_LOAD_CONFIG_DIRECTORY32_SIZE;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_LOAD_CONFIG_DIRECTORY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_LOAD_CONFIG_DIRECTORYItem 	= new TreeItem<>(IMAGE_LOAD_CONFIG_DIRECTORY);
//						IMAGE_LOAD_CONFIG_DIRECTORYItem.setExpanded(true);
						item.getChildren().add(IMAGE_LOAD_CONFIG_DIRECTORYItem);


						//0x00	DWORD	Characteristics
						name	= "Characteristics";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCharacteristicsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//						CharacteristicsItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CharacteristicsItem);


						//0x04	DWORD	TimeDateStamp
						name	= "TimeDateStamp";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						Date date 	= new Date(Long.parseLong(value, 16)*1000);
						analysis	= date.toString();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYTimeDateStampNotes;
						beforesize	= size;

						WinPE32TreeTableRecord TimeDateStamp				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> TimeDateStampItem	= new TreeItem<>(TimeDateStamp);
//						TimeDateStampItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(TimeDateStampItem);


						//0x08	WORD	MajorVersion
						name	= "MajorVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYMajorVersionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord MajorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MajorVersionItem	= new TreeItem<>(MajorVersion);
//						MajorVersionItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(MajorVersionItem);


						//0x0a	WORD	MinorVersion
						name	= "MinorVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYMinorVersionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord MinorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MinorVersionItem	= new TreeItem<>(MinorVersion);
//						MinorVersionItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(MinorVersionItem);


						//0x0c	DWORD	GlobalFlagsClear
						name	= "GlobalFlagsClear";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGlobalFlagsClearNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GlobalFlagsClear					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GlobalFlagsClearItem	= new TreeItem<>(GlobalFlagsClear);
//						GlobalFlagsClearItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GlobalFlagsClearItem);


						//0x10	DWORD	GlobalFlagsSet
						name	= "GlobalFlagsSet";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGlobalFlagsSetNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GlobalFlagsSet				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GlobalFlagsSetItem	= new TreeItem<>(GlobalFlagsSet);
//						GlobalFlagsSetItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GlobalFlagsSetItem);


						//0x14	DWORD	CriticalSectionDefaultTimeout
						name	= "CriticalSectionDefaultTimeout";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCriticalSectionDefaultTimeoutNotes;
						beforesize	= size;

						WinPE32TreeTableRecord CriticalSectionDefaultTimeout				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CriticalSectionDefaultTimeoutItem	= new TreeItem<>(CriticalSectionDefaultTimeout);
//						CriticalSectionDefaultTimeoutItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CriticalSectionDefaultTimeoutItem);


						//0x18	DWORD	DecommitFreeBloackThreshold
						name	= "DecommitFreeBloackThreshold";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYDecommitFreeBloackThresholdNotes;
						beforesize	= size;

						WinPE32TreeTableRecord DecommitFreeBloackThreshold					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> DecommitFreeBloackThresholdItem	= new TreeItem<>(DecommitFreeBloackThreshold);
//						DecommitFreeBloackThresholdItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(DecommitFreeBloackThresholdItem);


						//0x1c	DWORD	DecommitTotalFreeThreshold
						name	= "DecommitTotalFreeThreshold";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYDecommitTotalFreeThresholdNotes;
						beforesize	= size;

						WinPE32TreeTableRecord DecommitTotalFreeThreshold				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> DecommitTotalFreeThresholdItem	= new TreeItem<>(DecommitTotalFreeThreshold);
//						DecommitTotalFreeThresholdItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(DecommitTotalFreeThresholdItem);


						//0x20	DWORD	LockPrefixTable
						name	= "LockPrefixTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYLockPrefixTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord LockPrefixTable					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> LockPrefixTableItem	= new TreeItem<>(LockPrefixTable);
//						LockPrefixTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(LockPrefixTableItem);


						//0x24	DWORD	MaximumAllocationSize
						name	= "MaximumAllocationSize";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYMaximumAllocationSizeNotes;
						beforesize	= size;

						WinPE32TreeTableRecord MaximumAllocationSize				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MaximumAllocationSizeItem	= new TreeItem<>(MaximumAllocationSize);
//						MaximumAllocationSizeItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(MaximumAllocationSizeItem);


						//0x28	DWORD	VirtualMemoryThreshold
						name	= "VirtualMemoryThreshold";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYVirtualMemoryThresholdNotes;
						beforesize	= size;

						WinPE32TreeTableRecord VirtualMemoryThreshold				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> VirtualMemoryThresholdItem	= new TreeItem<>(VirtualMemoryThreshold);
//						VirtualMemoryThresholdItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(VirtualMemoryThresholdItem);


						//0x2c	DWORD	ProcessHeapFlags
						name	= "ProcessHeapFlags";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYProcessHeapFlagsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord ProcessHeapFlags					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> ProcessHeapFlagsItem	= new TreeItem<>(ProcessHeapFlags);
//						ProcessHeapFlagsItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(ProcessHeapFlagsItem);


						//0x30	DWORD	ProcessAffinityMask
						name	= "ProcessAffinityMask";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYProcessAffinityMaskNotes;
						beforesize	= size;

						WinPE32TreeTableRecord ProcessAffinityMask					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> ProcessAffinityMaskItem	= new TreeItem<>(ProcessAffinityMask);
//						ProcessAffinityMaskItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(ProcessAffinityMaskItem);


						//0x34	WORD	CSDVersion
						name	= "CSDVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCSDVersionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord CSDVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CSDVersionItem	= new TreeItem<>(CSDVersion);
//						CSDVersionItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CSDVersionItem);


						//0x36	WORD	Reserved1
						name	= "Reserved1";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYReserved1Notes;
						beforesize	= size;

						WinPE32TreeTableRecord Reserved1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> Reserved1Item	= new TreeItem<>(Reserved1);
//						Reserved1Item.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(Reserved1Item);


						//0x38	DWORD	EditList
						name	= "EditList";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYEditListNotes;
						beforesize	= size;

						WinPE32TreeTableRecord EditList					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> EditListItem	= new TreeItem<>(EditList);
//						EditListItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(EditListItem);


						//0x3c	DWORD	SecurityCookie
						name	= "SecurityCookie";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYSecurityCookieNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SecurityCookie				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SecurityCookieItem	= new TreeItem<>(SecurityCookie);
//						SecurityCookieItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(SecurityCookieItem);


						//0x40	DWORD	SEHandlerTable
						name	= "SEHandlerTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYSEHandlerTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SEHandlerTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SEHandlerTableItem	= new TreeItem<>(SEHandlerTable);
//						SEHandlerTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(SEHandlerTableItem);


						//0x44	DWORD	SEHandlerCount
						name	= "SEHandlerCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYSEHandlerCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SEHandlerCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SEHandlerCountItem	= new TreeItem<>(SEHandlerCount);
//						SEHandlerCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(SEHandlerCountItem);


						//0x48	DWORD	GuardCFCheckFunctionPointer
						name	= "GuardCFCheckFunctionPointer";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= "0x"+String.format("%08X", v).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFCheckFunctionPointerNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFCheckFunctionPointer					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFCheckFunctionPointerItem	= new TreeItem<>(GuardCFCheckFunctionPointer);
//						GuardCFCheckFunctionPointerItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFCheckFunctionPointerItem);


						//0x4C	DWORD	GuardCFDispatchFunctionPointer
						name	= "GuardCFDispatchFunctionPointer";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= "0x"+String.format("%08X", v).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFDispatchFunctionPointerNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFDispatchFunctionPointer					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFDispatchFunctionPointerItem	= new TreeItem<>(GuardCFDispatchFunctionPointer);
//						GuardCFDispatchFunctionPointerItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFDispatchFunctionPointerItem);


						//0x50	DWORD	GuardCFFunctionTable
						name	= "GuardCFFunctionTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= "0x"+String.format("%08X", v).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFFunctionTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFFunctionTable					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFFunctionTableItem	= new TreeItem<>(GuardCFFunctionTable);
//						GuardCFFunctionTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFFunctionTableItem);


						//0x54	DWORD	GuardCFFunctionCount
						name	= "GuardCFFunctionCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFFunctionCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFFunctionCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFFunctionCountItem	= new TreeItem<>(GuardCFFunctionCount);
//						GuardCFFunctionCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFFunctionCountItem);


						//0x58	DWORD	GuardFlags
						name	= "GuardFlags";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						if((v&0x100)!=0){
							analysis	+= "IMAGE_GUARD_CF_INSTRUMENTED(0x100)\n";
						}
						if((v&0x200)!=0){
							analysis	+= "IMAGE_GUARD_CFW_INSTRUMENTED(0x200)\n";
						}
						if((v&0x400)!=0){
							analysis	+= "IMAGE_GUARD_CF_FUNCTION_TABLE_PRESENT(0x400)\n";
						}
						if((v&0x1000)!=0){
							analysis	+= "IMAGE_GUARD_PROTECT_DELAYLOAD_IAT(0x1000)\n";
						}
						if((v&0x2000)!=0){
							analysis	+= "IMAGE_GUARD_DELAYLOAD_IAT_IN_ITS_OWN_SECTION(0x2000)\n";
						}
						if((v&0x4000)!=0){
							analysis	+= "IMAGE_GUARD_CF_EXPORT_SUPPRESSION_INFO_PRESENT(0x4000)\n";
						}
						if((v&0x8000)!=0){
							analysis	+= "IMAGE_GUARD_CF_ENABLE_EXPORT_SUPPRESSION(0x8000)\n";
						}
						if((v&0x10000)!=0){
							analysis	+= "IMAGE_GUARD_CF_LONGJUMP_TABLE_PRESENT(0x10000)\n";
						}
						if((v&0xF0000000)!=0){
							analysis	+= "IMAGE_GUARD_CF_FUNCTION_TABLE_SIZE_MASK(0xF0000000)\n";
							analysis	+= "=>the additional count of bytes per control flow guard function table entry=GuardFlags>>IMAGE_GUARD_CF_FUNCTION_TABLE_SIZE_SHIFT(28)="+(v>>28)+" bytes";
						}
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardFlagsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardFlags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardFlagsItem	= new TreeItem<>(GuardFlags);
//						GuardFlagsItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardFlagsItem);


						//0x5C	DWORD*3	CodeIntegrity
						name	= "CodeIntegrity";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD*3;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCodeIntegrityNotes;
						beforesize	= size;

						WinPE32TreeTableRecord CodeIntegrity				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CodeIntegrityItem	= new TreeItem<>(CodeIntegrity);
//						CodeIntegrityItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CodeIntegrityItem);


						//0x68	DWORD	GuardAddressTakenIatEntryTable
						name	= "GuardAddressTakenIatEntryTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= "0x"+String.format("%08X", v).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardAddressTakenIatEntryTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardAddressTakenIatEntryTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardAddressTakenIatEntryTableItem	= new TreeItem<>(GuardAddressTakenIatEntryTable);
//						GuardAddressTakenIatEntryTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardAddressTakenIatEntryTableItem);


						//0x6C	DWORD	GuardAddressTakenIatEntryCount
						name	= "GuardAddressTakenIatEntryCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardAddressTakenIatEntryCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardAddressTakenIatEntryCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardAddressTakenIatEntryCountItem	= new TreeItem<>(GuardAddressTakenIatEntryCount);
//						GuardAddressTakenIatEntryCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardAddressTakenIatEntryCountItem);


						//0x70	DWORD	GuardLongJumpTargetTable
						name	= "GuardLongJumpTargetTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= "0x"+String.format("%08X", v).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardLongJumpTargetTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardLongJumpTargetTable					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardLongJumpTargetTableItem	= new TreeItem<>(GuardLongJumpTargetTable);
//						GuardLongJumpTargetTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardLongJumpTargetTableItem);


						//0x74	DWORD	GuardLongJumpTargetCount
						name	= "GuardLongJumpTargetCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						analysis	= String.valueOf(v);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardLongJumpTargetCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardLongJumpTargetCount					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardLongJumpTargetCountItem	= new TreeItem<>(GuardLongJumpTargetCount);
//						GuardLongJumpTargetCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardLongJumpTargetCountItem);

					}else if(magicNumber.equals("020B")){	//PE32+

						//IMAGE_LOAD_CONFIG_DIRECTORY
						name		= "IMAGE_LOAD_CONFIG_DIRECTORY";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= IMAGE_LOAD_CONFIG_DIRECTORY64_SIZE;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_LOAD_CONFIG_DIRECTORY					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_LOAD_CONFIG_DIRECTORYItem 	= new TreeItem<>(IMAGE_LOAD_CONFIG_DIRECTORY);
//						IMAGE_LOAD_CONFIG_DIRECTORYItem.setExpanded(true);
						item.getChildren().add(IMAGE_LOAD_CONFIG_DIRECTORYItem);


						//0x00	DWORD	Characteristics
						name	= "Characteristics";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCharacteristicsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord Characteristics					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CharacteristicsItem	= new TreeItem<>(Characteristics);
//						CharacteristicsItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CharacteristicsItem);


						//0x04	DWORD	TimeDateStamp
						name	= "TimeDateStamp";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						Date date 	= new Date(Long.parseLong(value, 16)*1000);
						analysis	= date.toString();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYTimeDateStampNotes;
						beforesize	= size;

						WinPE32TreeTableRecord TimeDateStamp				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> TimeDateStampItem	= new TreeItem<>(TimeDateStamp);
//						TimeDateStampItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(TimeDateStampItem);


						//0x08	WORD	MajorVersion
						name	= "MajorVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYMajorVersionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord MajorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MajorVersionItem	= new TreeItem<>(MajorVersion);
//						MajorVersionItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(MajorVersionItem);


						//0x0a	WORD	MinorVersion
						name	= "MinorVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYMinorVersionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord MinorVersion					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MinorVersionItem	= new TreeItem<>(MinorVersion);
//						MinorVersionItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(MinorVersionItem);


						//0x0c	DWORD	GlobalFlagsClear
						name	= "GlobalFlagsClear";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGlobalFlagsClearNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GlobalFlagsClear					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GlobalFlagsClearItem	= new TreeItem<>(GlobalFlagsClear);
//						GlobalFlagsClearItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GlobalFlagsClearItem);


						//0x10	DWORD	GlobalFlagsSet
						name	= "GlobalFlagsSet";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGlobalFlagsSetNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GlobalFlagsSet				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GlobalFlagsSetItem	= new TreeItem<>(GlobalFlagsSet);
//						GlobalFlagsSetItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GlobalFlagsSetItem);


						//0x14	DWORD	CriticalSectionDefaultTimeout
						name	= "CriticalSectionDefaultTimeout";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCriticalSectionDefaultTimeoutNotes;
						beforesize	= size;

						WinPE32TreeTableRecord CriticalSectionDefaultTimeout				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CriticalSectionDefaultTimeoutItem	= new TreeItem<>(CriticalSectionDefaultTimeout);
//						CriticalSectionDefaultTimeoutItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CriticalSectionDefaultTimeoutItem);


						//0x18	ULONGLONG	DecommitFreeBloackThreshold
						name	= "DecommitFreeBloackThreshold";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYDecommitFreeBloackThresholdNotes;
						beforesize	= size;

						WinPE32TreeTableRecord DecommitFreeBloackThreshold					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> DecommitFreeBloackThresholdItem	= new TreeItem<>(DecommitFreeBloackThreshold);
//						DecommitFreeBloackThresholdItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(DecommitFreeBloackThresholdItem);


						//0x20	ULONGLONG	DecommitTotalFreeThreshold
						name	= "DecommitTotalFreeThreshold";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYDecommitTotalFreeThresholdNotes;
						beforesize	= size;

						WinPE32TreeTableRecord DecommitTotalFreeThreshold				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> DecommitTotalFreeThresholdItem	= new TreeItem<>(DecommitTotalFreeThreshold);
//						DecommitTotalFreeThresholdItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(DecommitTotalFreeThresholdItem);


						//0x28	ULONGLONG	LockPrefixTable
						name	= "LockPrefixTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYLockPrefixTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord LockPrefixTable					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> LockPrefixTableItem	= new TreeItem<>(LockPrefixTable);
//						LockPrefixTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(LockPrefixTableItem);


						//0x30	ULONGLONG	MaximumAllocationSize
						name	= "MaximumAllocationSize";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYMaximumAllocationSizeNotes;
						beforesize	= size;

						WinPE32TreeTableRecord MaximumAllocationSize				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> MaximumAllocationSizeItem	= new TreeItem<>(MaximumAllocationSize);
//						MaximumAllocationSizeItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(MaximumAllocationSizeItem);


						//0x38	ULONGLONG	VirtualMemoryThreshold
						name	= "VirtualMemoryThreshold";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl)+ " bytes";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYVirtualMemoryThresholdNotes;
						beforesize	= size;

						WinPE32TreeTableRecord VirtualMemoryThreshold				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> VirtualMemoryThresholdItem	= new TreeItem<>(VirtualMemoryThreshold);
//						VirtualMemoryThresholdItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(VirtualMemoryThresholdItem);


						//0x40	ULONGLONG	ProcessAffinityMask
						name	= "ProcessAffinityMask";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYProcessAffinityMaskNotes;
						beforesize	= size;

						WinPE32TreeTableRecord ProcessAffinityMask					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> ProcessAffinityMaskItem	= new TreeItem<>(ProcessAffinityMask);
//						ProcessAffinityMaskItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(ProcessAffinityMaskItem);


						//0x48	DWORD	ProcessHeapFlags
						name	= "ProcessHeapFlags";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYProcessHeapFlagsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord ProcessHeapFlags					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> ProcessHeapFlagsItem	= new TreeItem<>(ProcessHeapFlags);
//						ProcessHeapFlagsItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(ProcessHeapFlagsItem);


						//0x4c	WORD	CSDVersion
						name	= "CSDVersion";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCSDVersionNotes;
						beforesize	= size;

						WinPE32TreeTableRecord CSDVersion				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CSDVersionItem	= new TreeItem<>(CSDVersion);
//						CSDVersionItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CSDVersionItem);


						//0x4e	WORD	Reserved1
						name	= "Reserved1";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= WORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYReserved1Notes;
						beforesize	= size;

						WinPE32TreeTableRecord Reserved1				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> Reserved1Item	= new TreeItem<>(Reserved1);
//						Reserved1Item.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(Reserved1Item);


						//0x50	ULONGLONG	EditList
						name	= "EditList";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYEditListNotes;
						beforesize	= size;

						WinPE32TreeTableRecord EditList					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> EditListItem	= new TreeItem<>(EditList);
//						EditListItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(EditListItem);


						//0x58	ULONGLONG	SecurityCookie
						name	= "SecurityCookie";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYSecurityCookieNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SecurityCookie				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SecurityCookieItem	= new TreeItem<>(SecurityCookie);
//						SecurityCookieItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(SecurityCookieItem);


						//0x60	ULONGLONG	SEHandlerTable
						name	= "SEHandlerTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYSEHandlerTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SEHandlerTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SEHandlerTableItem	= new TreeItem<>(SEHandlerTable);
//						SEHandlerTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(SEHandlerTableItem);


						//0x68	ULONGLONG	SEHandlerCount
						name	= "SEHandlerCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYSEHandlerCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord SEHandlerCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> SEHandlerCountItem	= new TreeItem<>(SEHandlerCount);
//						SEHandlerCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(SEHandlerCountItem);


						//0x70	ULONGLONG	GuardCFCheckFunctionPointer
						name	= "GuardCFCheckFunctionPointer";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= "0x"+String.format("%016X", vl).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFCheckFunctionPointerNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFCheckFunctionPointer					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFCheckFunctionPointerItem	= new TreeItem<>(GuardCFCheckFunctionPointer);
//						GuardCFCheckFunctionPointerItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFCheckFunctionPointerItem);


						//0x78	ULONGLONG	GuardCFDispatchFunctionPointer
						name	= "GuardCFDispatchFunctionPointer";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= "0x"+String.format("%016X", vl).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFDispatchFunctionPointerNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFDispatchFunctionPointer					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFDispatchFunctionPointerItem	= new TreeItem<>(GuardCFDispatchFunctionPointer);
//						GuardCFDispatchFunctionPointerItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFDispatchFunctionPointerItem);


						//0x80	ULONGLONG	GuardCFFunctionTable
						name	= "GuardCFFunctionTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= "0x"+String.format("%016X", vl).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFFunctionTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFFunctionTable					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFFunctionTableItem	= new TreeItem<>(GuardCFFunctionTable);
//						GuardCFFunctionTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFFunctionTableItem);


						//0x88	ULONGLONG	GuardCFFunctionCount
						name	= "GuardCFFunctionCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToInt(value, false);
						analysis	= String.valueOf(vl);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardCFFunctionCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardCFFunctionCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardCFFunctionCountItem	= new TreeItem<>(GuardCFFunctionCount);
//						GuardCFFunctionCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardCFFunctionCountItem);


						//0x90	DWORD	GuardFlags
						name	= "GuardFlags";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v			= getStringToInt(value, false);
						if((v&0x100)!=0){
							analysis	+= "IMAGE_GUARD_CF_INSTRUMENTED(0x100)\n";
						}
						if((v&0x200)!=0){
							analysis	+= "IMAGE_GUARD_CFW_INSTRUMENTED(0x200)\n";
						}
						if((v&0x400)!=0){
							analysis	+= "IMAGE_GUARD_CF_FUNCTION_TABLE_PRESENT(0x400)\n";
						}
						if((v&0x1000)!=0){
							analysis	+= "IMAGE_GUARD_PROTECT_DELAYLOAD_IAT(0x1000)\n";
						}
						if((v&0x2000)!=0){
							analysis	+= "IMAGE_GUARD_DELAYLOAD_IAT_IN_ITS_OWN_SECTION(0x2000)\n";
						}
						if((v&0x4000)!=0){
							analysis	+= "IMAGE_GUARD_CF_EXPORT_SUPPRESSION_INFO_PRESENT(0x4000)\n";
						}
						if((v&0x8000)!=0){
							analysis	+= "IMAGE_GUARD_CF_ENABLE_EXPORT_SUPPRESSION(0x8000)\n";
						}
						if((v&0x10000)!=0){
							analysis	+= "IMAGE_GUARD_CF_LONGJUMP_TABLE_PRESENT(0x10000)\n";
						}
						if((v&0xF0000000)!=0){
							analysis	+= "IMAGE_GUARD_CF_FUNCTION_TABLE_SIZE_MASK(0xF0000000)\n";
							analysis	+= "=>the additional count of bytes per control flow guard function table entry=GuardFlags>>IMAGE_GUARD_CF_FUNCTION_TABLE_SIZE_SHIFT(28)="+(v>>28)+" bytes";
						}
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardFlagsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardFlags				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardFlagsItem	= new TreeItem<>(GuardFlags);
//						GuardFlagsItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardFlagsItem);


						//0x94	DWORD*3	CodeIntegrity
						name	= "CodeIntegrity";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD*3;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYCodeIntegrityNotes;
						beforesize	= size;

						WinPE32TreeTableRecord CodeIntegrity				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> CodeIntegrityItem	= new TreeItem<>(CodeIntegrity);
//						CodeIntegrityItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(CodeIntegrityItem);


						//0xA0	ULONGLONG	GuardAddressTakenIatEntryTable
						name	= "GuardAddressTakenIatEntryTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= "0x"+String.format("%016X", vl).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardAddressTakenIatEntryTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardAddressTakenIatEntryTable				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardAddressTakenIatEntryTableItem	= new TreeItem<>(GuardAddressTakenIatEntryTable);
//						GuardAddressTakenIatEntryTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardAddressTakenIatEntryTableItem);


						//0xA8	ULONGLONG	GuardAddressTakenIatEntryCount
						name	= "GuardAddressTakenIatEntryCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardAddressTakenIatEntryCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardAddressTakenIatEntryCount				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardAddressTakenIatEntryCountItem	= new TreeItem<>(GuardAddressTakenIatEntryCount);
//						GuardAddressTakenIatEntryCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardAddressTakenIatEntryCountItem);


						//0xB0	ULONGLONG	GuardLongJumpTargetTable
						name	= "GuardLongJumpTargetTable";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= "0x"+String.format("%016X", vl).toUpperCase();
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardLongJumpTargetTableNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardLongJumpTargetTable					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardLongJumpTargetTableItem	= new TreeItem<>(GuardLongJumpTargetTable);
//						GuardLongJumpTargetTableItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardLongJumpTargetTableItem);


						//0xB8	ULONGLONG	GuardLongJumpTargetCount
						name	= "GuardLongJumpTargetCount";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= ULONGLONG;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						vl			= getStringToLong(value, false);
						analysis	= String.valueOf(vl);
						notes		= IMAGE_LOAD_CONFIG_DIRECTORYGuardLongJumpTargetCountNotes;
						beforesize	= size;

						WinPE32TreeTableRecord GuardLongJumpTargetCount					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> GuardLongJumpTargetCountItem	= new TreeItem<>(GuardLongJumpTargetCount);
//						GuardLongJumpTargetCountItem.setExpanded(true);
						IMAGE_LOAD_CONFIG_DIRECTORYItem.getChildren().add(GuardLongJumpTargetCountItem);

					}
				}
			}
		}
	}

	private void makeImportAddressTable(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_IAT_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_IAT_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;

		//カウント
		int count		= 0;
		int sizeCount	= 0;

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		String strTmp	= "";
		int raw_v		= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_IAT_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_IAT_RVA, IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_IAT_RAW, false);
					rva			= getStringToInt(IMAGE_DIRECTORY_ENTRY_IAT_RVA, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;

					if(magicNumber.equals("010B")) {	//PE32

						while(sizeCount<IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE){

							//IMPORT_ADDRESS_TABLE
							name		= "IMPORT_ADDRESS_TABLE"+"["+count+"]";
							rawAddr		+= beforesize;
							raw			= rawAddr;
							offset		+= beforesize;
							rva			+= beforesize;
							size		= IMAGE_THUNK_DATA32_SIZE;
							value		= "";
							analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
							notes		= IMPORT_ADDRESS_TABLENotes;
							beforesize	= 0;
							v			= 0;

							WinPE32TreeTableRecord IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
							TreeItem<WinPE32TreeTableRecord> IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(IMPORT_ADDRESS_TABLE);
//							IMPORT_ADDRESS_TABLEItem.setExpanded(true);
							item.getChildren().add(IMPORT_ADDRESS_TABLEItem);


							//0x00	DWORD	ForwarderString/Function/Ordinal/AddressOfData
							name	= "";
							rawAddr	+= beforesize;
							raw		= rawAddr;
							offset	+= beforesize;
							rva		+= beforesize;
							size	= DWORD;
							value	= "";
							for(int i=offset+size-1; i>=offset; i-- ){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							analysis	= "";
							v	= getStringToInt(value, false);
							if((v & 0x80000000) != 0) { //Ordinalなら
								name	= "Ordinal";
								symbol	= (short)(v & 0xFFFF);
								analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
								notes		= IMPORT_ADDRESS_TABLEOrdinalNotes;
								IMPORT_ADDRESS_TABLE.setName(IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
							}else {	//AddressOfDataなら
								name	= "AddressOfData";
								if(v != 0){
									strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
									raw_v		= getStringToInt(strTmp, false);
									analysis	= "Raw=0x" + strTmp;
								}
								notes		= IMPORT_ADDRESS_TABLEAddressOfDataNotes;
							}
							beforesize	= size;

							WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
							TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//							recordItem.setExpanded(true);
							IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

							//IMAGE_IMPORT_BY_NAME作成
							if((v & 0x80000000) == 0 && !value.equals("00000000")) { //AddressOfDataなら
								//アドレスはファイル内を示しているかチェック
								int lastLineno	= binTableRecordList.size()-1;
								int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
								int maxAddress	= lastLineno*16+lastByteNum;

								if(raw_v<maxAddress){
									makeImageImportByName(recordItem, IMPORT_ADDRESS_TABLE, value, strTmp);
								}else{
									record.setCheck("*");
								}
							}

							strTmp	= "";
							raw_v	= 0;

							sizeCount	+= IMAGE_THUNK_DATA32_SIZE;

							count++;

						}

					}else if(magicNumber.equals("020B")){	//PE32+

						while(sizeCount<IMAGE_DIRECTORY_ENTRY_IAT_RVA_SIZE){

							//IMPORT_ADDRESS_TABLE
							name		= "IMPORT_ADDRESS_TABLE"+"["+count+"]";
							rawAddr		+= beforesize;
							raw			= rawAddr;
							offset		+= beforesize;
							rva			+= beforesize;
							size		= IMAGE_THUNK_DATA64_SIZE;
							value		= "";
							analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
							notes		= IMPORT_ADDRESS_TABLENotes;
							beforesize	= 0;

							WinPE32TreeTableRecord IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
							TreeItem<WinPE32TreeTableRecord> IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(IMPORT_ADDRESS_TABLE);
//							IMPORT_ADDRESS_TABLEItem.setExpanded(true);
							item.getChildren().add(IMPORT_ADDRESS_TABLEItem);


							//0x00	ULONGLONG	ForwarderString/Function/Ordinal/AddressOfData
							name	= "";
							rawAddr	+= beforesize;
							raw		= rawAddr;
							offset	+= beforesize;
							rva		= rva + beforesize;
							size	= ULONGLONG;
							value	= "";
							for(int i=offset+size-1; i>=offset; i-- ){
								value	+= String.format("%02X", data[i]).toUpperCase();
							}
							analysis	= "";
							vl	= getStringToLong(value, false);
							if((vl & Long.MIN_VALUE) != 0) { //Ordinalなら
								name	= "Ordinal";
								symbol	= (short)(vl & 0xFFFF);
								analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
								notes		= IMPORT_ADDRESS_TABLEOrdinalNotes;
								IMPORT_ADDRESS_TABLE.setName(IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
							}else {	//AddressOfDataなら
								name	= "AddressOfData";
								if(vl != 0){
									strTmp		= getRVAAddrToRawAddr(String.format("%08X", (int)vl).toUpperCase());
									raw_v		= getStringToInt(strTmp, false);
									analysis	= "Raw=0x" + strTmp;
								}
								notes		= IMPORT_ADDRESS_TABLEAddressOfDataNotes;
							}
							beforesize	= size;

							WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
							TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//							recordItem.setExpanded(true);
							IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

							//IMAGE_IMPORT_BY_NAME作成
							if((vl & Long.MIN_VALUE) == 0 && !value.equals("0000000000000000")) { //AddressOfDataなら
								//アドレスはファイル内を示しているかチェック
								int lastLineno	= binTableRecordList.size()-1;
								int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
								long maxAddress	= lastLineno*16+lastByteNum;

								if(raw_v<maxAddress){
									makeImageImportByName(recordItem, IMPORT_ADDRESS_TABLE, value.substring(8, 16), strTmp);
								}else{
									record.setCheck("*");
								}
							}

							strTmp	= "";
							raw_v	= 0;

							sizeCount	+= IMAGE_THUNK_DATA64_SIZE;

							count++;

						}
					}
				}
			}
		}
	}

	private void makeImageDelayImportDescriptor(TreeItem<WinPE32TreeTableRecord> item) {

		//Raw取得
		IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RAW	= getRVAAddrToRawAddr(IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA);

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		//データ取得用変数
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int rva			= 0;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		String notes	= "";

		//カウント
		int count = 0;
		int sizeCount	= 0;

		//オフセット基準
		int startOffset	= 0;
		int baseOffset	= 0;

		String strTmp	= "";
		int raw_v		= 0;


		//VirtualAddressおよびSizeはあるか？
		if(!IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA.equals("00000000") && IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA_SIZE!=0) {

			//どこのセクションにあるか？
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				//取得したセクションにデータがあれば作る
				if(section.addrCheck(IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA, IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA_SIZE)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					//セクションデータ取得
					data		= getBintableBytes(startSectionRawAddr, sectionRawSize);

					//開始アドレス設定
					rawAddr		= getStringToInt(IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RAW, false);

					//データオフセット設定
					offset		= rawAddr - startSectionRawAddr;
					startOffset	= offset;
					beforesize	= 0;

					while(sizeCount<IMAGE_DIRECTORY_ENTRY_DELAY_IMPORT_RVA_SIZE){

						//IMAGE_DELAY_IMPORT_DESCRIPTOR
						name		= "IMAGE_DELAY_IMPORT_DESCRIPTOR"+"["+count+"]";
						rawAddr		+= beforesize;
						raw			= rawAddr;
						offset		+= beforesize;
						rva			= startSectionRVA + offset;
						size		= IMAGE_DELAY_IMPORT_DESCRIPTOR_SIZE;
						value		= "";
						analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase()+"\n"+"SectionData="+section.getName();
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORNotes;
						beforesize	= 0;
						baseOffset	= offset;

						WinPE32TreeTableRecord IMAGE_DELAY_IMPORT_DESCRIPTOR				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-startOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> IMAGE_DELAY_IMPORT_DESCRIPTORItem 	= new TreeItem<>(IMAGE_DELAY_IMPORT_DESCRIPTOR);
//						IMAGE_DELAY_IMPORT_DESCRIPTORItem.setExpanded(true);
						item.getChildren().add(IMAGE_DELAY_IMPORT_DESCRIPTORItem);


						//0x00	DWORD	grAttrs
						name	= "grAttrs";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORgrAttrsNotes;
						beforesize	= size;

						WinPE32TreeTableRecord grAttrs					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> grAttrsItem	= new TreeItem<>(grAttrs);
//						grAttrsItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(grAttrsItem);


						//0x04	DWORD	szName
						name	= "szName";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORszNameNotes;
						beforesize	= size;

						WinPE32TreeTableRecord szName					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> szNameItem	= new TreeItem<>(szName);
//						szNameItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(szNameItem);

						//DLL_NAME作成
						if(!value.equals("00000000")){
							makeDelayImportDllName(szNameItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x08	DWORD	phmod
						name	= "phmod";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORphmodNotes;
						beforesize	= size;

						WinPE32TreeTableRecord phmod				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> phmodItem	= new TreeItem<>(phmod);
//						phmodItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(phmodItem);

						strTmp	= "";
						raw_v	= 0;


						//0x0c	DWORD	pIAT
						name	= "pIAT";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORpIATNotes;
						beforesize	= size;

						WinPE32TreeTableRecord pIAT					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> pIATItem	= new TreeItem<>(pIAT);
//						pIATItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(pIATItem);

						//DELAY_IMPORT_ADDRESS_TABLE作成
						if(!value.equals("00000000")){
							makeDelayImportAddressTable(pIATItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x10	DWORD	pINT
						name	= "pINT";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORpINTNotes;
						beforesize	= size;

						WinPE32TreeTableRecord pINT					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> pINTItem	= new TreeItem<>(pINT);
//						pINTItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(pINTItem);

						//DELAY_IMPORT_NAME_TABLE作成
						if(!value.equals("00000000")){
							makeDelayImportNameTable(pINTItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x14	DWORD	pBoundIAT
						name	= "pBoundIAT";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORpBoundIATNotes;
						beforesize	= size;

						WinPE32TreeTableRecord pBoundIAT				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> pBoundIATItem	= new TreeItem<>(pBoundIAT);
//						pBoundIATItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(pBoundIATItem);

						//DELAY_BOUND_IMPORT_ADDRESS_TABLE作成
						if(!value.equals("00000000")){
							makeDelayBoundImportAddressTable(pBoundIATItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x18	DWORD	pUnloadIAT
						name	= "pUnloadIAT";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						v	= getStringToInt(value, false);
						if(v != 0){
							strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
							raw_v		= getStringToInt(strTmp, false);
							analysis	= "Raw=0x" + strTmp;
						}
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORpUnloadIATNotes;
						beforesize	= size;

						WinPE32TreeTableRecord pUnloadIAT				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> pUnloadIATItem	= new TreeItem<>(pUnloadIAT);
//						pUnloadIATItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(pUnloadIATItem);

						//DELAY_UNLOAD_IMPORT_ADDRESS_TABLE作成
						if(!value.equals("00000000")){
							makeDelayUnloadImportAddressTable(pUnloadIATItem, value, strTmp);
						}

						strTmp	= "";
						raw_v	= 0;


						//0x1c	DWORD	dwTimeStamp
						name	= "dwTimeStamp";
						rawAddr	+= beforesize;
						raw		= rawAddr;
						offset	+= beforesize;
						rva		= startSectionRVA + offset;
						size	= DWORD;
						value	= "";
						for(int i=offset+size-1; i>=offset; i-- ){
							value	+= String.format("%02X", data[i]).toUpperCase();
						}
						analysis	= "";
						Date date 	= new Date(Long.parseLong(value, 16)*1000);
						analysis	= date.toString();
						notes		= IMAGE_DELAY_IMPORT_DESCRIPTORdwTimeStampNotes;
						beforesize	= size;

						WinPE32TreeTableRecord dwTimeStamp					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset-baseOffset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
						TreeItem<WinPE32TreeTableRecord> dwTimeStampItem	= new TreeItem<>(dwTimeStamp);
//						dwTimeStampItem.setExpanded(true);
						IMAGE_DELAY_IMPORT_DESCRIPTORItem.getChildren().add(dwTimeStampItem);

						//サイズ加算
						sizeCount	+= IMAGE_DELAY_IMPORT_DESCRIPTOR_SIZE;

						count++;
					}
				}
			}
		}
	}

	private void makeDelayImportDllName(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr) {

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
//		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int raw			= 0;
		int rawAddr		= 0;
		int offset		= 0;
		int rva			= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
//		long vl			= 0;
		String notes	= "";
		int addr		= 0;

		//0x00	BYTE	DllName[1];
		name		= "DllName";
		rawAddr		= startRawAddr;
		raw			= rawAddr;
		offset		= offset + beforesize;
		rva			= startRVA;
		size		= 0;
		value		= "";
		analysis	= "";
		addr		= raw;
		do{
			//データ取得
			dataSize	= BYTE;
			data		= getBintableBytes(addr, dataSize);
			value		+= String.format("%02X", data[0]).toUpperCase();
			analysis	+= String.format("%c", data[0]);
			addr++;
			size++;
		}while(data[0] != 0);
		notes		= DELAY_IMPORTDllNameNotes;
		beforesize	= size;
		v			= 0;

		WinPE32TreeTableRecord DllName					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
		TreeItem<WinPE32TreeTableRecord> DllNameItem	= new TreeItem<>(DllName);
//		DllNameItem.setExpanded(true);
		item.getChildren().add(DllNameItem);

	}

	private void makeDelayImportAddressTable(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= 0;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		if(magicNumber.equals("010B")) {	//PE32

			dataSize	= IMAGE_THUNK_DATA32_SIZE;

//			do{
				//DELAY_IMPORT_ADDRESS_TABLE
				name		= "DELAY_IMPORT_ADDRESS_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA32_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;
				v			= 0;

				WinPE32TreeTableRecord DELAY_IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(DELAY_IMPORT_ADDRESS_TABLE);
//				DELAY_IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);


				//0x00	DWORD	Function
				name	= "Function";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				v			= getStringToInt(value, false);
				notes		= DELAY_IMPORT_ADDRESS_TABLEFunctionNotes;
				beforesize	= size;

				WinPE32TreeTableRecord Function					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FunctionItem	= new TreeItem<>(Function);
//				FunctionItem.setExpanded(true);
				DELAY_IMPORT_ADDRESS_TABLEItem.getChildren().add(FunctionItem);

//				//IMAGE_IMPORT_BY_NAME作成
//				if(!value.equals("00000000")) {
//					//アドレスはファイル内を示しているかチェック
//					int lastLineno	= binTableRecordList.size()-1;
//					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
//					int maxAddress	= lastLineno*16+lastByteNum;
//
//					if(v<maxAddress){
//					makeImageImportByName(FunctionItem, value, String.format("%08X", v).toUpperCase());
//					}else{
//						Function.setCheck("*");
//					}
//				}
//				count++;
//
//			}while(!value.equals("00000000"));


		}else if(magicNumber.equals("020B")){	//PE32+

			dataSize	= IMAGE_THUNK_DATA64_SIZE;

//			do{
				//DELAY_IMPORT_ADDRESS_TABLE
				name		= "DELAY_IMPORT_ADDRESS_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA64_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;

				WinPE32TreeTableRecord DELAY_IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(DELAY_IMPORT_ADDRESS_TABLE);
//				DELAY_IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);


				//0x00	ULONGLONG	Function
				name	= "Function";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		= rva + beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				vl			= getStringToLong(value, false);
				notes		= DELAY_IMPORT_ADDRESS_TABLEFunctionNotes;
				beforesize	= size;

				WinPE32TreeTableRecord Function					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> FunctionItem	= new TreeItem<>(Function);
//				FunctionItem.setExpanded(true);
				DELAY_IMPORT_ADDRESS_TABLEItem.getChildren().add(FunctionItem);

//				//IMAGE_IMPORT_BY_NAME作成
//				if(!value.equals("0000000000000000")) {
//					//アドレスはファイル内を示しているかチェック
//					int lastLineno	= binTableRecordList.size()-1;
//					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
//					long maxAddress	= lastLineno*16+lastByteNum;
//
//					if(vl<maxAddress){
//						makeImageImportByName(FunctionItem, value.substring(8, 16), String.format("%08X", vl).toUpperCase());
//					}else{
//						Function.setCheck("*");
//					}
//				}
//				count++;
//
//			}while(!value.equals("0000000000000000"));

		}
	}

	private void makeDelayImportNameTable(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= 0;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		String strTmp	= "";
		int raw_v		= 0;

		if(magicNumber.equals("010B")) {	//PE32

			dataSize	= IMAGE_THUNK_DATA32_SIZE;

			do{
				//DELAY_IMPORT_NAME_TABLE
				name		= "DELAY_IMPORT_NAME_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA32_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_IMPORT_NAME_TABLENotes;
				beforesize	= 0;
				v			= 0;

				WinPE32TreeTableRecord DELAY_IMPORT_NAME_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_IMPORT_NAME_TABLEItem 	= new TreeItem<>(DELAY_IMPORT_NAME_TABLE);
//				DELAY_IMPORT_NAME_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_IMPORT_NAME_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	DWORD	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				v	= getStringToInt(value, false);
				if((v & 0x80000000) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(v & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= DELAY_IMPORT_NAME_TABLEOrdinalNotes;
					DELAY_IMPORT_NAME_TABLE.setName(DELAY_IMPORT_NAME_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= DELAY_IMPORT_NAME_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				DELAY_IMPORT_NAME_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if((v & 0x80000000) == 0 && !value.equals("00000000")) { //AddressOfDataなら
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					int maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, DELAY_IMPORT_NAME_TABLE, value, strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("00000000"));

		}else if(magicNumber.equals("020B")){	//PE32+

			dataSize	= IMAGE_THUNK_DATA64_SIZE;

			do{
				//DELAY_IMPORT_NAME_TABLE
				name		= "DELAY_IMPORT_NAME_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA64_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_IMPORT_NAME_TABLENotes;
				beforesize	= 0;

				WinPE32TreeTableRecord DELAY_IMPORT_NAME_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_IMPORT_NAME_TABLEItem 	= new TreeItem<>(DELAY_IMPORT_NAME_TABLE);
//				DELAY_IMPORT_NAME_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_IMPORT_NAME_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	ULONGLONG	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		= rva + beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				vl	= getStringToLong(value, false);
				if((vl & Long.MIN_VALUE) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(vl & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= DELAY_IMPORT_NAME_TABLEOrdinalNotes;
					DELAY_IMPORT_NAME_TABLE.setName(DELAY_IMPORT_NAME_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(vl != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", (int)vl).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= DELAY_IMPORT_NAME_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				DELAY_IMPORT_NAME_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if((vl & Long.MIN_VALUE) == 0 && !value.equals("0000000000000000")) { //AddressOfDataなら
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					long maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, DELAY_IMPORT_NAME_TABLE, value.substring(8, 16), strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("0000000000000000"));
		}
	}

	private void makeDelayBoundImportAddressTable(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= 0;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		String strTmp	= "";
		int raw_v		= 0;

		if(magicNumber.equals("010B")) {	//PE32

			dataSize	= IMAGE_THUNK_DATA32_SIZE;

			do{
				//DELAY_BOUND_IMPORT_ADDRESS_TABLE
				name		= "DELAY_BOUND_IMPORT_ADDRESS_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA32_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_BOUND_IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;
				v			= 0;

				WinPE32TreeTableRecord DELAY_BOUND_IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_BOUND_IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(DELAY_BOUND_IMPORT_ADDRESS_TABLE);
//				DELAY_BOUND_IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_BOUND_IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	DWORD	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				v	= getStringToInt(value, false);
				if((v & 0x80000000) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(v & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= DELAY_BOUND_IMPORT_ADDRESS_TABLEOrdinalNotes;
					DELAY_BOUND_IMPORT_ADDRESS_TABLE.setName(DELAY_BOUND_IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= DELAY_BOUND_IMPORT_ADDRESS_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				DELAY_BOUND_IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if(!value.equals("00000000")) {
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					int maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, DELAY_BOUND_IMPORT_ADDRESS_TABLE, value, strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("00000000"));

		}else if(magicNumber.equals("020B")){	//PE32+

			dataSize	= IMAGE_THUNK_DATA64_SIZE;

			do{
				//DELAY_BOUND_IMPORT_ADDRESS_TABLE
				name		= "DELAY_BOUND_IMPORT_ADDRESS_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA64_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_BOUND_IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;

				WinPE32TreeTableRecord DELAY_BOUND_IMPORT_ADDRESS_TABLE					= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_BOUND_IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(DELAY_BOUND_IMPORT_ADDRESS_TABLE);
//				DELAY_BOUND_IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_BOUND_IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	ULONGLONG	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		= rva + beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				vl	= getStringToLong(value, false);
				if((vl & Long.MIN_VALUE) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(vl & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= DELAY_BOUND_IMPORT_ADDRESS_TABLEOrdinalNotes;
					DELAY_BOUND_IMPORT_ADDRESS_TABLE.setName(DELAY_BOUND_IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(vl != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", (int)vl).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= DELAY_BOUND_IMPORT_ADDRESS_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				DELAY_BOUND_IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if(!value.equals("0000000000000000")) {
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					long maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, DELAY_BOUND_IMPORT_ADDRESS_TABLE, value.substring(8, 16), strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("0000000000000000"));

		}
	}

	private void makeDelayUnloadImportAddressTable(TreeItem<WinPE32TreeTableRecord> item, String strRVAAddr, String strRawAddr){

		//開始アドレス取得
		int startRawAddr		= getStringToInt(strRawAddr, false);
		int startRVA			= getStringToInt(strRVAAddr, false);
		int addrDiff			= startRVA - startRawAddr;

		//データ取得用変数
		int dataSize	= 0;
		byte[] data		= null;

		//設定用変数
		String name		= "";
		int rawAddr		= startRawAddr;
		int raw			= 0;
		int rva			= startRVA;
		int offset		= 0;
		int beforesize	= 0;
		int size		= 0;
		String value	= "";
		String analysis	= "";
		int v			= 0;
		long vl			= 0;
		String notes	= "";
		short symbol	= 0;
		int count		= 0;

		String strTmp	= "";
		int raw_v		= 0;

		if(magicNumber.equals("010B")) {	//PE32

			dataSize	= IMAGE_THUNK_DATA32_SIZE;

			do{
				//DELAY_UNLOAD_IMPORT_ADDRESS_TABLE
				name		= "DELAY_UNLOAD_IMPORT_ADDRESS_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA32_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_UNLOAD_IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;
				v			= 0;

				WinPE32TreeTableRecord DELAY_UNLOAD_IMPORT_ADDRESS_TABLE				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(DELAY_UNLOAD_IMPORT_ADDRESS_TABLE);
//				DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	DWORD	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		+= beforesize;
				size	= DWORD;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				v	= getStringToInt(value, false);
				if((v & 0x80000000) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(v & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= DELAY_UNLOAD_IMPORT_ADDRESS_TABLEOrdinalNotes;
					DELAY_UNLOAD_IMPORT_ADDRESS_TABLE.setName(DELAY_UNLOAD_IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(v != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", v).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= DELAY_UNLOAD_IMPORT_ADDRESS_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if(!value.equals("00000000")) {
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					int maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, DELAY_UNLOAD_IMPORT_ADDRESS_TABLE, value, strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("00000000"));

		}else if(magicNumber.equals("020B")){	//PE32+

			dataSize	= IMAGE_THUNK_DATA64_SIZE;

			do{
				//DELAY_UNLOAD_IMPORT_ADDRESS_TABLE
				name		= "DELAY_UNLOAD_IMPORT_ADDRESS_TABLE"+"["+count+"]";
				rawAddr		+= beforesize;
				raw			= rawAddr;
				offset		= 0x0;
				rva			+= beforesize;
				size		= IMAGE_THUNK_DATA64_SIZE;
				value		= "";
				analysis	= "RVA-Raw=0x"+String.format("%08X", rva-raw).toUpperCase();
				notes		= DELAY_UNLOAD_IMPORT_ADDRESS_TABLENotes;
				beforesize	= 0;

				WinPE32TreeTableRecord DELAY_UNLOAD_IMPORT_ADDRESS_TABLE				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem 	= new TreeItem<>(DELAY_UNLOAD_IMPORT_ADDRESS_TABLE);
//				DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem.setExpanded(true);
				item.getChildren().add(DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem);

				//データ取得
				data		= getBintableBytes(rawAddr, dataSize);

				//0x00	ULONGLONG	ForwarderString/Function/Ordinal/AddressOfData
				name	= "";
				rawAddr	+= beforesize;
				raw		= rawAddr;
				offset	+= beforesize;
				rva		= rva + beforesize;
				size	= ULONGLONG;
				value	= "";
				for(int i=offset+size-1; i>=offset; i-- ){
					value	+= String.format("%02X", data[i]).toUpperCase();
				}
				analysis	= "";
				vl	= getStringToLong(value, false);
				if((vl & Long.MIN_VALUE) != 0) { //Ordinalなら
					name	= "Ordinal";
					symbol	= (short)(vl & 0xFFFF);
					analysis	= "Ordinal=" + String.format("%04X", symbol).toUpperCase();
					notes		= DELAY_UNLOAD_IMPORT_ADDRESS_TABLEOrdinalNotes;
					DELAY_UNLOAD_IMPORT_ADDRESS_TABLE.setName(DELAY_UNLOAD_IMPORT_ADDRESS_TABLE.getName()+":"+analysis);
				}else {	//AddressOfDataなら
					name	= "AddressOfData";
					if(vl != 0){
						strTmp		= getRVAAddrToRawAddr(String.format("%08X", (int)vl).toUpperCase());
						raw_v		= getStringToInt(strTmp, false);
						analysis	= "Raw=0x" + strTmp;
					}
					notes		= DELAY_UNLOAD_IMPORT_ADDRESS_TABLEAddressOfDataNotes;
				}
				beforesize	= size;

				WinPE32TreeTableRecord record				= new WinPE32TreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", rva).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, analysis, notes);
				TreeItem<WinPE32TreeTableRecord> recordItem	= new TreeItem<>(record);
//				recordItem.setExpanded(true);
				DELAY_UNLOAD_IMPORT_ADDRESS_TABLEItem.getChildren().add(recordItem);

				//IMAGE_IMPORT_BY_NAME作成
				if(!value.equals("0000000000000000")) {
					//アドレスはファイル内を示しているかチェック
					int lastLineno	= binTableRecordList.size()-1;
					int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();
					long maxAddress	= lastLineno*16+lastByteNum;

					if(raw_v<maxAddress){
						makeImageImportByName(recordItem, DELAY_UNLOAD_IMPORT_ADDRESS_TABLE, value.substring(8, 16), strTmp);
					}else{
						record.setCheck("*");
					}
				}

				strTmp	= "";
				raw_v	= 0;

				count++;

			}while(!value.equals("0000000000000000"));

		}
	}

	protected int getBinTableLastByteNum(){

		if(binTableRecordList.isEmpty()){
			return 0;
		}

		int lastLineno	= binTableRecordList.size()-1;
		int lastByteNum	= binTableRecordList.get(lastLineno).getBlankColumnStartBinNumber();

		return lastLineno*0x10+lastByteNum;
	}

	private String getRVAAddrToRawAddr(String strRVAAddr) {

		//セクション用変数
		Section section				= null;
		Iterator<Section> iterator	= sectionList.iterator();
		int startSectionRawAddr		= 0;
		int sectionRawSize			= 0;
		int startSectionRVA			= 0;
		int sectionRVASize			= 0;
		int addrDiff				= 0;

		int v	= 0;

		String strRawAddr	= "00000000";

		if(strRVAAddr==null || strRVAAddr=="" || strRVAAddr.equals("00000000")){
			return strRawAddr;
		}

		if(magicNumber.equals("010B")) {	//PE32
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				if(section.addrCheck(strRVAAddr, 1)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					v	= getStringToInt(strRVAAddr, false);
					v	= v-addrDiff;
					strRawAddr	= String.format("%08X", v).toUpperCase();

					break;
				}
			}
		}else if(magicNumber.equals("020B")){	//PE32+
			while(iterator.hasNext()){
				section	= (Section)iterator.next();

				if(section.addrCheck(strRVAAddr, 1)){

					//セクション情報取得
					startSectionRawAddr	= section.getRawAddress();
					sectionRawSize		= section.getRawSize();
					startSectionRVA		= section.getVirtualAddress();
					sectionRVASize		= section.getVirtualSize();
					addrDiff			= section.getDiff();

					v	= getStringToInt(strRVAAddr, false);
					v	= v-addrDiff;
					strRawAddr	= String.format("%08X", v).toUpperCase();

					break;
				}
			}
		}

		return strRawAddr;
	}

	private String getAddStrAddr(String strAddr1, boolean endian1, String strAddr2, boolean endian2) {

		int intAddr1	= getStringToInt(strAddr1, endian1);
		int intAddr2	= getStringToInt(strAddr2, endian2);
		int intAddr		= intAddr1 + intAddr2;
		String strAddr	= String.format("%08X", intAddr).toUpperCase();

		return strAddr;
	}

	protected int getStringToInt(String str, boolean little) {

		int num 			= 0;
		byte[] bytes	 	= null;
		ByteBuffer bytesBuf = null;

		bytes	= parseHexBinary(str);
		bytesBuf = ByteBuffer.wrap(bytes);

		if(little) {
			bytesBuf.order(ByteOrder.LITTLE_ENDIAN);
		}

		if(bytes.length == 2) {
			num	= (int)bytesBuf.getShort(0);
		}else {
			num = bytesBuf.getInt(0);
		}

//		System.out.println("str="+str);
//		System.out.println("little="+little);
//		System.out.println("num="+num);

		return num;
	}

	protected long getStringToLong(String str, boolean little) {

		long num 			= 0;
		byte[] bytes	 	= null;
		ByteBuffer bytesBuf = null;

		bytes	= parseHexBinary(str);
		bytesBuf = ByteBuffer.wrap(bytes);

		if(little) {
			bytesBuf.order(ByteOrder.LITTLE_ENDIAN);
		}

		num	= bytesBuf.getLong(0);

//		System.out.println("str="+str);
//		System.out.println("little="+little);
//		System.out.println("num="+num);

		return num;
	}

	protected byte[] getBintableBytes(int startAddr, int size) {

//		byte[] startBytes = null;
//		ByteBuffer startBuf = null;

		int lineno		= 0;
		int offset		= 0;
		String dataStr	= null;
		byte[] data		= null;
		int datacount	= 0;

		//開始番地（文字列）を開始番地（数値）に変換する
//		startBytes	= DatatypeConverter.parseHexBinary(startStr);
//		startBuf = ByteBuffer.wrap(startBytes);
//		startBuf.order(ByteOrder.LITTLE_ENDIAN);
//		//System.out.println(startBuf.getInt(0));

		//開始番地からリストの開始行数とオフセットを求める
		lineno	= startAddr / 16;
		offset	= startAddr % 16;

//		System.out.println("lineno="+lineno);
//		System.out.println("offset="+offset);

		//バイナリのリストからデータを取得する
		BinTableRecord binTableRecord	= binTableRecordList.get(lineno);
		data	= new byte[size];

		if(offset+size >= 16) {	//次の行にまたがる場合
			//最初の1行
			for(int i=offset; i<16; i++){
				dataStr = binTableRecord.getBinData(i);
				data[datacount] = parseHexBinary(dataStr)[0];
				datacount++;
			}
			lineno++;

			//次の行から
			while(datacount < size) {
				binTableRecord 	= binTableRecordList.get(lineno);
				for(int j=0; j<16 ;j++){
//					System.out.println("lineno="+lineno);
//					System.out.println("j="+j);
//					System.out.println("datacount="+datacount);
//					System.out.println("size="+size);
					if(datacount < size) {
						dataStr = binTableRecord.getBinData(j);
						data[datacount] = parseHexBinary(dataStr)[0];
						datacount++;
					}else {
						break;
					}
				}
				lineno++;
			}

		}else {
			//最初の1行
			for(int i=offset; i<offset+size; i++){
				dataStr = binTableRecord.getBinData(i);
				data[datacount]	= parseHexBinary(dataStr)[0];
				datacount++;
			}
		}

		return data;
	}


//	private void makeItem(byte[] data, String name, int raw, int offset, int size , String notes ,TreeItem<Win32PETreeTableRecord> item) {
//
//	String value	= "";
//	for(int i=offset+size-1; i>=offset; i-- ){
//		value	+= String.format("%02X", data[i]).toUpperCase();
//	}
//
//	Win32PETreeTableRecord record					= new Win32PETreeTableRecord(name, String.format("%08X", raw).toUpperCase(), String.format("%08X", offset).toUpperCase(), String.format("%08X", size).toUpperCase(), value, notes);
//	TreeItem<Win32PETreeTableRecord> recordItem	= new TreeItem<>(record);
////	recordItem.setExpanded(true);
//	item.getChildren().add(recordItem);
//
//}

	@FXML
	protected void onClose(ActionEvent evt) {
		System.exit(0);
	}

	@FXML
	protected void onReadMe(ActionEvent evt) {

		String alertType				= "INFORMATION";
		String title					= "ReadMe";
		String headerText				= "P+Viewer";
		String contentText				= "Author: Shuichiro Endo";
		String expandableContentText	= "";

		try {
			BufferedReader br		= new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("ReadMe.txt")));
			String str	= "";

			while((str = br.readLine()) != null) {
				contentText	+= str;
				contentText	+= "\n";
			}

			br.close();
		}catch(Exception e) {
			String message	= "An error occured.";
			idConsole.setText(message);
			StringWriter sw	= new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			alertMessageBox("ERROR", "ERROR", "ERROR", "An error occured.", sw.toString());
		}

		try {
			BufferedReader br		= new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("Manual.txt")));
			String str	= "";

			while((str = br.readLine()) != null) {
				expandableContentText	+= str;
				expandableContentText	+= "\n";
			}

			br.close();
		}catch(Exception e) {
			String message	= "An error occured.";
			idConsole.setText(message);
			StringWriter sw	= new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			alertMessageBox("ERROR", "ERROR", "ERROR", "An error occured.", sw.toString());
		}

		alertMessageBox(alertType, title, headerText, contentText, expandableContentText);

	}

	@FXML
	protected void onInputKey(ActionEvent evt) {

		String title			= "Key Input";
		String headerText		= "Key Input";
		String contentText		= "Key:";
		String hash				= "2baf98674c17ac229b339e848376616f8344ead350a6887d0790dde50246a486";
		String potato			= "";

		TextInputDialog dialog	= new TextInputDialog();
		dialog.setTitle(title);
		dialog.setHeaderText(headerText);
		dialog.setContentText(contentText);

		Optional<String> result = dialog.showAndWait();

		if(result.isPresent()){
			potato				= toEncryptedHashValue("SHA-256", result.get());

			if(potato.equals(hash)){
				//機能解放
				idFileExport.setDisable(false);
				idBinTable.setEditable(true);
				idRerun.setDisable(false);
			}
		}
	}

	@FXML
	protected void onDarkMode(ActionEvent evt) {

		Scene scene			= stage.getScene();
		List<String> styles	= scene.getStylesheets();
		styles.clear();

		if(darkmode==false){
			styles.add(getClass().getResource("application_winpe32_dark.css").toExternalForm());
			darkmode	= true;
		}else{
			styles.add(getClass().getResource("application_winpe32.css").toExternalForm());
			darkmode	= false;
		}

	}

	private String toEncryptedHashValue(String algorithmName, String value) {
	    MessageDigest md = null;
	    StringBuilder sb = null;
	    try {
	        md = MessageDigest.getInstance(algorithmName);
	    } catch (NoSuchAlgorithmException e) {
			String message	= "An error occured.";
			idConsole.setText(message);
			StringWriter sw	= new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			alertMessageBox("ERROR", "ERROR", "ERROR", "An error occured.", sw.toString());
	    }
	    md.update(value.getBytes());
	    sb = new StringBuilder();
	    for (byte b : md.digest()) {
	        String hex = String.format("%02x", b);
	        sb.append(hex);
	    }
	    return sb.toString();
	}

	protected void alertMessageBox(String alertType, String title, String headerText, String contentText, String expandableContentText) {

		Alert alert;

		if(alertType.equals("INFORMATION")) {
			alert	= new Alert(AlertType.INFORMATION);
		}else if(alertType.equals("ERROR")){
			alert	= new Alert(AlertType.ERROR);
		}else if(alertType.equals("WARNING")){
			alert	= new Alert(AlertType.WARNING);
		}else {
			alert	= new Alert(AlertType.NONE);
		}

		alert.setTitle(title);
		alert.setHeaderText(headerText);
		alert.setContentText(contentText);

		if(!expandableContentText.isEmpty()) {
			TextArea textArea	= new TextArea(expandableContentText);
			textArea.setEditable(false);
			alert.getDialogPane().setExpandableContent(textArea);
		}

		alert.setResizable(true);
		alert.getDialogPane().setPrefSize(600, 700);

		alert.showAndWait();

	}

	protected void setConsoleMessage(String message){
		idConsole.setText(message);
	}

	protected void setConsoleClear(){
		idConsole.clear();
	}

}

