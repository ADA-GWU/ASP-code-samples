BOOKS = []
FINE_PER_DAY = 0.50


class Book:
    def __init__(self, title, copies):
        self.title = title
        self.available = copies
        BOOKS.append(self)


class Member:
    def __init__(self, name, email):
        self.name = name
        self.email = email
        self.balance = 0.0


class Library:

    def borrow(self, member, title):
        for book in BOOKS:
            if book.title == title and book.available > 0:
                book.available -= 1
                print(f"Email to {member.email}: you borrowed '{title}'")
                return True
        print("Not available")
        return False

    def return_book(self, member, title, days_late, send_email):
        for book in BOOKS:
            if book.title == title:
                book.available += 1
                member.balance += days_late * FINE_PER_DAY
                if send_email:
                    print(f"Email to {member.email}: thanks for returning '{title}'")

    def print_report(self, as_html):
        if as_html:
            print("<ul>")
            for book in BOOKS:
                print(f"<li>{book.title}: {book.available}</li>")
            print("</ul>")
        else:
            for book in BOOKS:
                print(f"{book.title}: {book.available}")

    def celsius_to_fahrenheit(self, c):
        return c * 9 / 5 + 32


if __name__ == "__main__":
    Book("Clean Code", 1)
    Book("Effective Java", 2)
    aysel = Member("Aysel", "aysel@example.com")

    lib = Library()
    lib.borrow(aysel, "Clean Code")
    lib.return_book(aysel, "Clean Code", 4, True)
    lib.print_report(False)
    print("Balance:", aysel.balance)
