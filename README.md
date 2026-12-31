<a id="readme-top"></a>

<!-- PROJECT HEADER -->
<div align="center">
  <h3 align="center">DataTrade</h3>

  <p align="center">
    A desktop trading simulator with a random market and virtual money
    <br />
    <a href="#about-the-project"><strong>Explore the Documentation »</strong></a>
    <br />
    <br />
    <a href="https://github.com/belarminooO/trading-simulator/issues">Report Bug</a>
    ·
    <a href="https://github.com/belarminooO/trading-simulator/issues">Request Feature</a>
  </p>
</div>

<!-- TABLE OF CONTENTS -->
<details>
  <summary>Table of Contents</summary>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#built-with">Built With</a></li>
        <li><a href="#features--key-highlights">Features & Key Highlights</a></li>
      </ul>
    </li>
    <li><a href="#architecture">Architecture</a></li>
    <li>
      <a href="#how-it-works">How It Works</a>
      <ul>
        <li><a href="#what-happens-in-a-trade">What Happens in a Trade</a></li>
      </ul>
    </li>
    <li><a href="#lessons-learned">Lessons Learned</a></li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation--running-locally">Installation & Running Locally</a></li>
      </ul>
    </li>
    <li><a href="#usage">Usage</a></li>
    <li><a href="#contact">Contact</a></li>
    <li><a href="#acknowledgments">Acknowledgments</a></li>
  </ol>
</details>

---

<!-- ABOUT THE PROJECT -->
## About The Project

**DataTrade** is a small desktop trading simulator. It shows the price of a fictional share in a live chart and lets the user buy and sell with virtual money, to see how each decision changes the balance and the total value of the account.

It is a personal Java project, started in **2024** to practise Swing interfaces, object-oriented programming and file storage. The first version had only the login and registration windows. The market, the account, the chart and the tests were added later, and now the application covers the complete cycle: create an account, follow the price, trade and continue on another day.

No charting library is used. The chart is drawn line by line with `Graphics2D`, and it adjusts its scale to the prices that are visible.

<div align="center">
  <a href="preview/demo.mp4"><img src="preview/demo.webp" alt="DataTrade: registration, login and some trades" width="800"></a>
  <br>
  <a href="preview/demo.mp4">Click here to watch/download the video demo »</a>
</div>

### Built With

* ![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
* ![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Features & Key Highlights

**Live Chart:** a new simulated price arrives every second, with a variation of about 1%. The last 120 prices stay visible.

<div align="center">
  <img src="preview/dashboard.png" alt="Main window after some trades" width="800">
  <br>
  <em>Main window after some trades</em>
</div>

**Virtual Account:** each trader starts with 10,000 in virtual money. The top bar always shows the price, the balance, the shares and the total value.

**Buying and Selling:** it is impossible to buy without enough money or to sell shares that the trader does not have.

**Registration and Login:** passwords need at least eight characters, a number and a symbol, and are stored as a salted PBKDF2 hash.

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="preview/login.png" alt="Login" width="390"><br><em>Login</em></td>
      <td align="center"><img src="preview/register.png" alt="Registration" width="390"><br><em>Registration</em></td>
    </tr>
  </table>
</div>

**Saved Between Sessions:** the balance and the shares are written to an XML file after each trade.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ARCHITECTURE -->
## Architecture

```mermaid
flowchart LR
    L[LoginMenu] --> X[TraderXml]
    S[SignInMenu] --> X
    X <--> F[(traders.xml)]
    L & S --> D[DataTrader]
    D --> M[Mercado: random prices]
    D --> C[conta: balance and shares]
    M --> G[GraficoPanel]
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- HOW IT WORKS -->
## How It Works

### What Happens in a Trade

```mermaid
sequenceDiagram
    actor T as Trader
    participant W as DataTrader
    participant C as conta
    participant X as TraderXml
    T->>W: Choose quantity and press Comprar
    W->>C: Buy at the current price
    alt enough balance
        C-->>W: Balance and shares updated
        W->>X: Save the account
        W-->>T: Confirmation and new total
    else not enough balance
        C-->>W: Trade refused
        W-->>T: Error message
    end
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- LESSONS LEARNED -->
## Lessons Learned

* **Validate where it matters:** the account class refuses invalid trades, whatever window asks for them.
* **Custom drawing:** the chart is drawn with `Graphics2D`, scaled to the lowest and highest visible price.
* **Password storage:** the original password is never needed after registration.
* **Testing with randomness:** the market receives its random generator from outside, so the tests can use a fixed seed.
* **Small steps:** starting with two windows and adding one responsibility at a time kept the code easy to change.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- GETTING STARTED -->
## Getting Started

### Prerequisites

* JDK 11 or later

### Installation & Running Locally

1. Clone the repository
   ```bash
   git clone https://github.com/belarminooO/trading-simulator.git
   cd trading-simulator
   ```
2. Start the application
   ```bash
   ./run.sh
   ```
3. Run the tests
   ```bash
   ./run.sh test
   ```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- USAGE -->
## Usage

Register an account, choose a quantity and use **Comprar** to buy or **Vender** to sell. The bar at the top shows the balance, the shares and the total value.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- CONTACT -->
## Contact

Belarmino Sacate

<img src="https://skillicons.dev/icons?i=linkedin" width="20" alt="LinkedIn"/> [LinkedIn Profile](https://www.linkedin.com/in/belarmino-sacate-1b830037b/)

<img src="https://skillicons.dev/icons?i=gmail" width="20" alt="Email"/> [belarmino.s.bs@gmail.com](mailto:belarmino.s.bs@gmail.com)

Project Link: [https://github.com/belarminooO/trading-simulator](https://github.com/belarminooO/trading-simulator)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ACKNOWLEDGMENTS -->
## Acknowledgments

* [Java Swing documentation](https://docs.oracle.com/javase/tutorial/uiswing/)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
