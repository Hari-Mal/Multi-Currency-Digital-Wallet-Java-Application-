# Multi-Currency-Digital-Wallet-Java-Application-

This project is a Digital Wallet Application developed in Java, designed to handle multiple currencies and simulate real-world wallet operations. The system demonstrates Object-Oriented Programming (OOP) concepts including abstract classes, interfaces, inheritance, and polymorphism to create a modular and extensible application.

Key Features:

Wallet Management: Users can load money, spend funds, and view wallet balance at any time.

Currency Conversion: The wallet supports multi-currency transactions using a simulated exchange rate provider, with rates dynamically generated in JSON format.

OOP Design:

Abstract Class: Wallet defines common wallet operations.

Interface: ExchangeRateProvider allows flexible implementation of exchange rate logic.

Implementation Class: WalletImpl handles wallet operations and currency conversion using exchange rates.

Simulated Exchange Rates: ExchangeRateProviderImpl generates random exchange rates between 0.5 and 1.0 to mimic real-world currency conversions.

Interactive Testing: The application demonstrates loading money, spending, currency conversion, and displays wallet information at various stages to verify correctness.

Technologies Used: Java, JSON, Random Number Generation, OOP Principles

Outcome:
The project effectively models a multi-currency digital wallet, showcasing the ability to handle financial operations, currency conversions, and dynamic data simulation in Java, while adhering to clean OOP design principles
