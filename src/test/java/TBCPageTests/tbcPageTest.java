package TBCPageTests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class tbcPageTest extends BaseTest{
    @Test
    public  void Scenario1 (){


            //  გვერდის გახსნა

            Locator coockies = page.locator("//button[text()=' თანხმობა ']");
            if(coockies.isVisible()){coockies.click();}
            //  კალკულატორის მოძებნა და შემოწმება, რომ ნამდვილად მოიძებნა
        Locator linkSelf = page.locator(".ng-star-inserted").nth(7);
        linkSelf.click();
        Locator transfers = page.locator("text=სამომხმარებლო");
        transfers.click();
        Locator button = page.locator("//a[@href='/ka/loans/consumer-loan/digital']//button[contains(text(),'პირობები')]");
        button.click();


        Locator calculator = page.locator("text=კალკულატორი");
            calculator.click();

            assertThat(calculator).isVisible();
            System.out.println("კალკულატორი მოიძებნა");


           // სესხის თანხის ჩაწერა
            page.locator("#tbcx-text-input-1").hover();
            Locator amountInput = page.locator("#tbcx-text-input-1").first();

            amountInput.click();
            amountInput.fill("3000");
            assertThat(amountInput).hasValue("3000");
            String amountValue = amountInput.inputValue();
            System.out.println("სესხის თანხა - "+amountValue+"  ლარი");

            //  სესხის ვადის მითითება
            Locator durationInput = page.locator("#tbcx-text-input-2").first();

            durationInput.click();
            durationInput.fill("48");
            assertThat(durationInput).hasValue("48");
            String durationValue = durationInput.inputValue();
            System.out.println("სესხის ვადა - "+durationValue+"  თვე");
            if(coockies.isVisible()){coockies.click();}

//დაანგარიშებული თანხის შემოწმება
           Locator amount = page.locator("//div[contains(@class,'tbcx-pw-calculated-info__top-title')]//div[contains(@class,'tbcx-pw-calculated-info__number')][2]//span");
           StringBuilder b=new StringBuilder();
            int length=amount.all().size();
           for(int i=0; i<length; i++){
               System.out.print(amount.nth(i).innerText());
               b.append(amount.nth(i).innerText());
           }
            String monthlyPaymentString = b.toString().trim();

            if(monthlyPaymentString.endsWith("₾") || monthlyPaymentString.endsWith("ლ")) {
                monthlyPaymentString = monthlyPaymentString.substring(0, monthlyPaymentString.length() - 1);
            }
            monthlyPaymentString = monthlyPaymentString.replaceAll("[^0-9]", "");
            amount.first();
            double monthlyPayment = Double.parseDouble(monthlyPaymentString);
            System.out.println(monthlyPayment + "   - თანხა დაიანგარიშა!");






            // თანხის ცვლილება
            amountInput.click();
            amountInput.fill("5000");
            assertThat(amountInput).hasValue("5000");
            String updatedAmount = durationInput.inputValue();
            System.out.println("განახლებული თანხა არის - "+updatedAmount+"  ლარი");
            System.out.println("სესხის ვადა - "+durationValue+"  თვე");

            StringBuilder c=new StringBuilder();
            for(int i=0; i<length; i++){
                System.out.print(amount.nth(i).innerText());
                c.append(amount.nth(i).innerText());
            }
            String monthlyPaymentString2 = c.toString().trim();

            if(monthlyPaymentString2.endsWith("₾") || monthlyPaymentString2.endsWith("ლ")) {
                monthlyPaymentString2 = monthlyPaymentString2.substring(0, monthlyPaymentString2.length() - 1);
            }
            monthlyPaymentString2 = monthlyPaymentString2.replaceAll("[^0-9]", "");
            amount.first();
            double monthlyPayment2 = Double.parseDouble(monthlyPaymentString2);
            System.out.println(monthlyPayment2 + "   - თანხა ხელმეორედ დაანგარიშდა!");
            if(monthlyPayment!=monthlyPayment2){
                System.out.println("პირველი დაანგარიშებული თანხა განსხვავებულია მეორედ დაანგარიშებული თანხისგან");
            }

        }
        @Test
    public void Scenario2 (){

            Locator coockies = page.locator("//button[text()=' თანხმობა ']");
            if(coockies.isVisible()){coockies.click();}

            Locator linkSelf = page.locator(".ng-star-inserted").nth(7);
            linkSelf.click();
            Locator transfers = page.locator("text=ფულადი გზავნილები");
            transfers.click();

                        Locator moneyTransfersPage = page.locator("text= სწრაფი ფულადი გზავნილები ");
                        assertThat(moneyTransfersPage).isVisible();
                        System.out.println("გზავნილების გვერდი მოიძებნა");

                        // საკომისიოს ველზე გადასვლა
                        Locator countFees = page.locator("text=გზავნილის გაგზავნის საკომისიო").first();
                        countFees.hover();
                        countFees.click();

                        Locator amount = page.locator("#tbcx-text-input-1");
                        amount.fill("1000");

                        Locator dropdown = page.locator(".tbcx-dropdown-selector__selection-text__slot__container");
                        dropdown.click();
            page.getByText("EUR").last().click();

                        Locator dropdown2 = page.locator(".tbcx-bg-color-higher");
                        dropdown2.click();
                        page.getByText("საბერძნეთი").last().click();
            Locator transferSystemCard = page.locator(".tbcx-pw-money-transfer-fee-calculator__cards");
            assertThat(transferSystemCard.first()).isVisible();
            System.out.println("შედეგი არ არის ცარიელი");
            Locator cards = page.locator(".tbcx-pw-money-transfer-fee-calculator__cards");

            cards.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(10000));
            assertThat(cards).isVisible();

            assertThat(cards).containsText("საკომისიო");
            System.out.println("საკომისიო დათვლილია");
            assertThat(page.locator("text=შეცდომა")).hasCount(0);
            assertThat(page.locator("text=Error")).hasCount(0);
            assertThat(page.locator("text=Failed")).hasCount(0);
            System.out.println("შეცდომა არ მოიძებნა");


        }
        @Test
    public void Scenario3 (){

            Locator coockies = page.locator("//button[text()=' თანხმობა ']");
            if(coockies.isVisible()){coockies.click();}

            Locator linkSelf = page.locator(".ng-star-inserted").nth(7);
            linkSelf.click();
            Locator offers = page.locator("text= შეთავაზებები").nth(0);
            offers.click();
            Locator allOffers = page.locator("text=ვრცლად").nth(0);
            allOffers.click(); //ყველა შეთავაზება

//ექსტრას შეთავაზება ვადაგასულია და ლინკით ვერ გადავედი, ამიტომ სხვა შეთავაზება ავიღე და H1 არ აქვს, H2 ვნახე

           Locator offer = page.locator(".tbcx-pw-card__info").nth(2);
            offer.click();
            Locator heroImage = page.locator(".app-textpage-header__media-box img");
            assertThat(heroImage).isVisible();
            System.out.println("ბანერი ხილვადია");
            Locator offerTitle = page.locator(".app-textpage-header__title").nth(0);
            assertThat(offerTitle).isVisible();
            System.out.println("შეთავაზების სათაური ხილვადია");
            Locator discountBadge = page.locator(".tbcx-pw-text-badge--primary");
            assertThat(discountBadge).isVisible();
            System.out.println("ფასდაკლება ხილვადია");
            Locator description = page.locator(".app-rich-text-paragraph").nth(0);
            description.hover();
            assertThat(description).isVisible();
            System.out.println("ფასდაკლების აღწერა ხილვადია");





        }

    }

