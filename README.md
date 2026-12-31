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

<div align="center">
  <a href="preview/demo.mp4"><img src="preview/demo.gif" alt="DataTrade demo" width="800"></a>
  <br>
  <a href="preview/demo.mp4">Click here to watch/download the video demo »</a>
</div>

This repository contains **DataTrade**, a personal Java project started in **2024** to practise Swing interfaces, object-oriented programming and file storage.

The primary goal of this project is to simulate the basic cycle of a trading application: create an account, follow a price and buy or sell shares. Prices are random and the money is virtual.

> [!NOTE]
> The first version had only the login and registration windows. The market, the account and the tests were added later. The interface is in Portuguese.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Built With

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Features & Key Highlights

**Live Chart:** a new simulated price arrives every second.

<div align="center">
  <img src="preview/dashboard.png" alt="Main window after some trades" width="800">
  <br>
  <em>Main window after some trades</em>
</div>

**Virtual Account:** each trader starts with 10,000 in virtual money. The balance and shares are saved after each trade.

**Registration and Login:** passwords need at least eight characters, a number and a symbol, and are stored as a salted hash.

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="preview/login.png" alt="Login" width="380"><br><em>Login</em></td>
      <td align="center"><img src="preview/register.png" alt="Registration" width="380"><br><em>Registration</em></td>
    </tr>
  </table>
</div>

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

<!-- LESSONS LEARNED -->
## Lessons Learned

* **Validate where it matters:** the account class refuses invalid trades, whatever window asks for them.
* **Custom drawing:** the chart is drawn with `Graphics2D`, scaled to the lowest and highest visible price.
* **Password storage:** the original password is never needed after registration.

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

Belarmino Sacate - [LinkedIn Profile](https://www.linkedin.com/in/belarmino-sacate-1b830037b/) - [GitHub Profile](https://github.com/belarminooO)

Project Link: [https://github.com/belarminooO/trading-simulator](https://github.com/belarminooO/trading-simulator)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ACKNOWLEDGMENTS -->
## Acknowledgments

* [Java Swing documentation](https://docs.oracle.com/javase/tutorial/uiswing/)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
