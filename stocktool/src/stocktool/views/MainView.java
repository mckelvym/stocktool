package stocktool.views;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.EventListener;
import java.util.List;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;
import org.eclipse.ui.progress.UIJob;

import stocktool.events.BuyResultEvent;
import stocktool.events.CalculateBuyEvent;
import stocktool.events.CalculateSellEvent;
import stocktool.events.SellResultEvent;
import stocktool.listeners.DefaultedSelectionListener;
import stocktool.listeners.MainViewListenable;
import stocktool.listeners.NumberVerifyListener;
import stocktool.managers.ManagerSingleton;
import stocktool.util.DialogFactory;
import stocktool.util.Message;
import stocktool.views.interfaces.IMainViewInterface;

public class MainView extends ViewPart implements IMainViewInterface
{
	// TODO Set initial preferences
	// TODO Save preferences
	// TODO Add update
	// TODO Multiplatform export
	// TODO Convert to feature project

	public static final String			ID	= "stocktool.view";
	private Label						amountLabel;
	private Text						amountText;
	private Button						calculateButton;
	private Label						currentPriceOrNumSharesLabel;
	private Text						currentPriceOrNumSharesText;
	private DialogFactory				dialogFactory;
	private Label						finalPriceLabel;
	private Text						finalPriceText;
	private Label						gainLossLabel;
	private Text						gainLossText;
	private GridData					gridData;
	private final List<EventListener>	m_Listeners;
	private final IMainViewInterface	m_View;
	private final NumberVerifyListener	numberVerifyListener;
	private Label						numSharesOrPurchasePriceLabel;
	private Text						numSharesOrPurchasePriceText;
	private Label						percentChangeLabel;
	private Text						percentChangeText;
	private Text						m_CapitalOrWorthText;
	private Text						m_ShareCostOrCountText;
	private Text						m_TargetPriceText;
	private Text						m_TradingFeeText;
	private Text						m_ResultSharesOrPriceText;
	private Text						m_CapitalDifferenceText;
	private Text						m_PercentChangeText;
	private Label						tradingFeeLabel;
	private Text						tradingFeeText;
	private final DecimalFormat			twoDecimalFormatter;
	private Combo						typeCombo;
	private Label						typeLabel;

	public MainView()
	{
		numberVerifyListener = new NumberVerifyListener();
		m_Listeners = new ArrayList<EventListener>();
		m_View = this;
		twoDecimalFormatter = new DecimalFormat("#.##");

	}

	@Override
	public void addEventListener(final EventListener p_Listener)
	{
		if (!m_Listeners.contains(p_Listener))
		{
			m_Listeners.add(p_Listener);
		}
	}

	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	@Override
	public void createPartControl(final Composite parent)
	{
		parent.setLayout(new GridLayout(2, false));

		final Group grpMarketSide = new Group(parent, SWT.NONE);
		grpMarketSide.setLayoutData(new GridData(SWT.CENTER, SWT.CENTER, true,
				false, 2, 1));
		grpMarketSide.setText("Market Side");
		grpMarketSide.setLayout(new GridLayout(2, false));

		final Button btnBuy = new Button(grpMarketSide, SWT.RADIO);
		btnBuy.setSelection(true);
		btnBuy.setText("Buy");
		btnBuy.addSelectionListener(new DefaultedSelectionListener()
		{
			
			@Override
			public void widgetSelected(SelectionEvent e)
			{
				// TODO Auto-generated method stub
				
			}
		});

		final Button btnSell = new Button(grpMarketSide, SWT.RADIO);
		btnSell.setText("Sell");
		btnSell.addSelectionListener(new DefaultedSelectionListener()
		{
			
			@Override
			public void widgetSelected(SelectionEvent e)
			{
				// TODO Auto-generated method stub
				
			}
		});
		// if (text.equalsIgnoreCase("buy"))
		// {
		// amountLabel.setText("Investment Amount");
		// currentPriceOrNumSharesLabel.setText("Current Price");
		// finalPriceLabel.setText("Anticipated Price");
		// tradingFeeLabel.setText("Trading Fee");
		// numSharesOrPurchasePriceLabel.setText("Number of Shares");
		//
		// }
		// else if (text.equalsIgnoreCase("sell"))
		// {
		// amountLabel.setText("Purchase Worth");
		// currentPriceOrNumSharesLabel.setText("Shares");
		// finalPriceLabel.setText("Sell Price");
		// tradingFeeLabel.setText("Trading Fee");
		// numSharesOrPurchasePriceLabel.setText("Purchase Price");

		final Label lblCapitalBasis = new Label(parent, SWT.NONE);
		lblCapitalBasis.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER,
				false, false, 1, 1));
		lblCapitalBasis.setText("Capital / Basis");

		m_CapitalOrWorthText = new Text(parent, SWT.BORDER | SWT.RIGHT);
		m_CapitalOrWorthText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Label lblCostPerShare = new Label(parent, SWT.NONE);
		lblCostPerShare.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER,
				false, false, 1, 1));
		lblCostPerShare.setText("Cost Per Share / # Shares");

		m_ShareCostOrCountText = new Text(parent, SWT.BORDER | SWT.RIGHT);
		m_ShareCostOrCountText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Label lblTargetPrice = new Label(parent, SWT.NONE);
		lblTargetPrice.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		lblTargetPrice.setText("Target Price");

		m_TargetPriceText = new Text(parent, SWT.BORDER | SWT.RIGHT);
		m_TargetPriceText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Label lblTradingFee = new Label(parent, SWT.NONE);
		lblTradingFee.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		lblTradingFee.setText("Trading Fee");

		m_TradingFeeText = new Text(parent, SWT.BORDER | SWT.RIGHT);
		m_TradingFeeText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Label label = new Label(parent, SWT.SEPARATOR | SWT.HORIZONTAL);
		label.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false, 2,
				1));
		label.setAlignment(SWT.CENTER);

		final Label lblNumberOfShares = new Label(parent, SWT.NONE);
		lblNumberOfShares.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER,
				false, false, 1, 1));
		lblNumberOfShares.setText("Number of Shares / Purchase Price");

		m_ResultSharesOrPriceText = new Text(parent, SWT.BORDER | SWT.READ_ONLY | SWT.RIGHT);
		m_ResultSharesOrPriceText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Label lblGainLoss = new Label(parent, SWT.NONE);
		lblGainLoss.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		lblGainLoss.setText("Gain / Loss");

		m_CapitalDifferenceText = new Text(parent, SWT.BORDER | SWT.READ_ONLY | SWT.RIGHT);
		m_CapitalDifferenceText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Label lblChange = new Label(parent, SWT.NONE);
		lblChange.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		lblChange.setText("% Change");

		m_PercentChangeText = new Text(parent, SWT.BORDER | SWT.READ_ONLY | SWT.RIGHT);
		m_PercentChangeText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false, false,
				1, 1));

		final Button btnCalculate = new Button(parent, SWT.NONE);
		btnCalculate.addSelectionListener(new DefaultedSelectionListener()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				if (btnBuy.getSelection())
				{
					MainViewListenable.fireCalculateBuyClicked(
							m_Listeners,
							new CalculateBuyEvent(m_View, m_CapitalOrWorthText.getText(),
									m_ShareCostOrCountText.getText(), m_TargetPriceText.getText(), m_TradingFeeText
											.getText()));
				}
				else if (btnSell.getSelection())
				{
					MainViewListenable.fireCalculateSellClicked(
							m_Listeners,
							new CalculateSellEvent(m_View, m_CapitalOrWorthText.getText(),
									m_ShareCostOrCountText.getText(), m_TargetPriceText.getText(), m_TradingFeeText
											.getText()));
				}
			}
		});
		btnCalculate.setLayoutData(new GridData(SWT.CENTER, SWT.CENTER, false,
				false, 2, 1));
		btnCalculate.setText("Calculate");
		new Label(parent, SWT.NONE);

		VerifySecondaryId();
		dialogFactory = new DialogFactory(getViewSite().getShell(),
				getViewSite().getShell().getText());
	}

	@Override
	public void removeEventListener(final EventListener p_Listener)
	{
		if (m_Listeners.contains(p_Listener))
		{
			m_Listeners.remove(p_Listener);
		}
	}

	@Override
	public void setBuyResult(final BuyResultEvent p_Result)
	{
		new UIJob("Displaying buy result")
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor monitor)
			{
				m_ResultSharesOrPriceText.setText(p_Result.getNumberOfSharesString());
				m_CapitalDifferenceText.setText(p_Result.getCapitalDifferenceString());
				m_PercentChangeText.setText(p_Result.getPercentChangeString() + "%");
				return Status.OK_STATUS;
			}
		}.schedule();
	}

	@Override
	public void setError(final String p_Message)
	{
		Message.setError(p_Message);
	}

	/**
	 * Passing the focus request to the viewer's control.
	 */
	@Override
	public void setFocus()
	{
		// viewer.getControl().setFocus();
	}

	@Override
	public void setInfo(final String p_Message)
	{
		Message.setInfo(p_Message);
	}

	@Override
	public void setSellResult(final SellResultEvent p_Result)
	{
		new UIJob("Displaying sell result")
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor monitor)
			{
				m_ResultSharesOrPriceText.setText(p_Result.getPurchasePriceString());
				m_CapitalDifferenceText.setText(p_Result.getCapitalDifferenceString());
				m_PercentChangeText.setText(p_Result.getPercentChangeString() + "%");
				return Status.OK_STATUS;
			}
		}.schedule();
	}

	/**
	 * Verifies that the view has a secondary id. If it does not have one, the
	 * view will "self-destruct."
	 */
	private void VerifySecondaryId()
	{
		// get the secondary id that the view was created with
		final String secondaryId = getViewSite().getSecondaryId();

		// If the secondary id was null that means that Eclipse opened the view,
		// and not us. That's bad because it
		// creates a view without a secondary ID and causes the view to be
		// "different" from one that we opened ourselves.
		// Thus, if we see a view opened without an ID, we quickly close it and
		// tell the "open new action" to open
		// the same view right away. The result may be a very slight flicker as
		// the old view comes to existance and is
		// destroyed right away, but it's mostly not noticeable by the end user.
		if (secondaryId == null)
		{
			// we need to do it asynchronously as we can't close the view until
			// the create code has finished
			Display.getDefault().asyncExec(new Runnable()
			{
				@Override
				public void run()
				{
					// destroy ourselves
					getViewSite().getPage().hideView(MainView.this);
					ManagerSingleton.getInstance().setupSection();
				}
			});

			// return now as we're done with the non-secondary-id view
			return;
		}
	}
}