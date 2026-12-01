package com.ieamericanenglish.app

/**
 * Examples transcribed from the supplied grammar examples document.
 * Lesson numbers 1..74; 1,101 English/Persian example pairs.
 */
internal val grammarExamplesByLesson: Map<Int, List<Pair<String, String>>> by lazy {
    val source = """
1	I drink coffee.	من قهوه می‌نوشم.
1	She reads books.	او کتاب می‌خواند.
1	They play football.	آن‌ها فوتبال بازی می‌کنند.
1	My father works in a bank.	پدرم در یک بانک کار می‌کند.
1	The children eat breakfast at 7.	بچه‌ها ساعت ۷ صبحانه می‌خورند.
1	We watched a movie last night.	ما دیشب یک فیلم تماشا کردیم.
1	She bought a new phone yesterday.	او دیروز یک گوشی جدید خرید.
1	My sister gave me a nice gift.	خواهرم به من یک هدیه قشنگ داد.
1	He always drinks tea in the morning.	او همیشه صبح‌ها چای می‌نوشد.
1	The teacher explained the lesson to the students carefully.	معلم درس را با دقت به دانش‌آموزان توضیح داد.
2	I am a student.	من دانش‌آموز هستم.
2	You are my friend.	تو دوست من هستی.
2	He is a doctor.	او (مرد) دکتر است.
2	She is a teacher.	او (زن) معلم است.
2	It is a cat.	آن یک گربه است.
2	We are ready.	ما آماده‌ایم.
2	They are at home.	آن‌ها در خانه هستند.
2	Ali and I are classmates.	علی و من هم‌کلاسی هستیم.
2	My mother and father are kind.	مادر و پدرم مهربان هستند.
2	You and your brother are late.	تو و برادرت دیر کرده‌اید.
3	I am tired.	من خسته هستم.
3	I'm tired.	من خسته‌ام.
3	You are late.	تو دیر کرده‌ای.
3	You're late.	تو دیر کرده‌ای.
3	He is a driver.	او راننده است.
3	He's a driver.	او راننده است.
3	She is happy.	او خوشحال است.
3	She's happy.	او خوشحال است.
3	It is cold today.	امروز سرد است.
3	It's cold today.	امروز سرد است.
3	We are students.	ما دانش‌آموز هستیم.
3	We're students.	ما دانش‌آموزیم.
3	They are busy.	آن‌ها مشغول‌اند.
3	They're busy.	آن‌ها مشغول‌اند.
3	My parents are at work.	والدینم سر کار هستند.
4	I am not tired.	من خسته نیستم.
4	She is not at home.	او در خانه نیست.
4	They aren't ready.	آن‌ها آماده نیستند.
4	It isn't cold today.	امروز سرد نیست.
4	We are not late.	ما دیر نکرده‌ایم.
4	Are you a student?	آیا تو دانش‌آموزی؟
4	Is he at work?	آیا او سر کار است؟
4	Is she your sister?	آیا او خواهر توست؟
4	Are they from Iran?	آیا آن‌ها اهل ایران هستند؟
4	Is it your bag?	آیا این کیف توست؟
4	Aren't you tired?	آیا تو خسته نیستی؟
4	Is this your first time here?	آیا این اولین بار توست که اینجایی؟
4	Why are you late?	چرا دیر کرده‌ای؟
4	Where is my phone?	گوشی من کجاست؟
4	Are your parents at home?	آیا والدینت در خانه هستند؟
5	a book → two books	یک کتاب → دو کتاب
5	a car → three cars	یک ماشین → سه ماشین
5	a box → two boxes	یک جعبه → دو جعبه
5	a city → many cities	یک شهر → شهرهای زیاد
5	a child → three children	یک کودک → سه کودک
5	a man → two men	یک مرد → دو مرد
5	a woman → four women	یک زن → چهار زن
5	a tooth → my teeth	یک دندان → دندان‌های من
5	a foot → two feet	یک پا → دو پا
5	a mouse → two mice	یک موش → دو موش
5	a sheep → many sheep	یک گوسفند → گوسفندهای زیاد
5	a fish → two fish	یک ماهی → دو ماهی
5	a knife → two knives	یک چاقو → دو چاقو
5	a person → five people	یک شخص → پنج نفر
5	a child's toy → the children's toys	اسباب‌بازی یک کودک → اسباب‌بازی‌های بچه‌ها
6	I have a dog.	من یک سگ دارم.
6	She is a teacher.	او یک معلم است.
6	I saw an elephant.	من یک فیل دیدم.
6	He ate an apple.	او یک سیب خورد.
6	This is a university.	این یک دانشگاه است.
6	It took an hour.	یک ساعت طول کشید.
6	The sun is bright today.	خورشید امروز درخشان است.
6	Please close the door.	لطفاً در را ببند.
6	The book on the table is mine.	کتاب روی میز مال من است.
6	I love music.	من موسیقی را دوست دارم.
6	She goes to school every day.	او هر روز به مدرسه می‌رود.
6	We visited the museum yesterday.	ما دیروز از موزه بازدید کردیم.
6	A doctor must be careful.	یک پزشک باید مراقب باشد.
6	He is the best student in the class.	او بهترین دانش‌آموز کلاس است.
6	The rich should help the poor.	ثروتمندان باید به فقرا کمک کنند.
7	I have two books.	من دو کتاب دارم.
7	There are three chairs in the room.	سه صندلی در اتاق وجود دارد.
7	She bought some apples.	او چند سیب خرید.
7	I need some water.	من کمی آب نیاز دارم.
7	There isn't much milk left.	شیر زیادی باقی نمانده است.
7	How many students are there?	چند دانش‌آموز وجود دارد؟
7	How much sugar do you want?	چقدر شکر می‌خواهی؟
7	I have a little money.	من کمی پول دارم.
7	She has few friends.	او دوستان کمی دارد.
7	We need some information.	ما به کمی اطلاعات نیاز داریم.
7	He gave me a piece of advice.	او به من یک نصیحت کرد.
7	I bought two bottles of water.	من دو بطری آب خریدم.
7	There is a lot of furniture in the house.	مبلمان زیادی در خانه وجود دارد.
7	She has a lot of homework tonight.	او امشب تکلیف زیادی دارد.
7	Much of the information was useful.	بخش زیادی از اطلاعات مفید بود.
8	I saw him yesterday.	من او را دیروز دیدم.
8	She called me last night.	او دیشب به من زنگ زد.
8	We invited them to the party.	ما آن‌ها را به مهمانی دعوت کردیم.
8	Please help us.	لطفاً به ما کمک کن.
8	This book is mine.	این کتاب مال من است.
8	That car is yours.	آن ماشین مال توست.
8	The red bag is hers.	کیف قرمز مال اوست.
8	These shoes are his.	این کفش‌ها مال اوست.
8	The house is ours.	خانه مال ماست.
8	Those toys are theirs.	آن اسباب‌بازی‌ها مال آن‌هاست.
8	I gave her my phone number.	من شماره تلفنم را به او دادم.
8	He told us an interesting story.	او یک داستان جالب به ما گفت.
8	The teacher explained it to them.	معلم آن را برای آن‌ها توضیح داد.
8	A friend of mine lives in Tehran.	یکی از دوستان من در تهران زندگی می‌کند.
8	This is a photo of hers.	این عکسی از اوست.
9	I go to work by bus.	من با اتوبوس به سر کار می‌روم.
9	She drinks tea every morning.	او هر صبح چای می‌نوشد.
9	They live in Shiraz.	آن‌ها در شیراز زندگی می‌کنند.
9	He works in a hospital.	او در یک بیمارستان کار می‌کند.
9	We study English every day.	ما هر روز انگلیسی می‌خوانیم.
9	The sun rises in the east.	خورشید از شرق طلوع می‌کند.
9	Water boils at 100°C.	آب در ۱۰۰ درجه می‌جوشد.
9	She speaks three languages.	او به سه زبان صحبت می‌کند.
9	The train leaves at 8 AM.	قطار ساعت ۸ صبح حرکت می‌کند.
9	My brother plays football on Fridays.	برادرم جمعه‌ها فوتبال بازی می‌کند.
9	If it rains, we will stay home.	اگر باران ببارد، ما در خانه می‌مانیم.
9	The meeting starts tomorrow at 10.	جلسه فردا ساعت ۱۰ شروع می‌شود.
9	He always helps his friends.	او همیشه به دوستانش کمک می‌کند.
9	Birds fly south in winter.	پرندگان در زمستان به سمت جنوب پرواز می‌کنند.
9	She doesn't eat meat.	او گوشت نمی‌خورد.
10	I don't like coffee.	من قهوه دوست ندارم.
10	She doesn't live here.	او اینجا زندگی نمی‌کند.
10	They don't work on Sundays.	آن‌ها یکشنبه‌ها کار نمی‌کنند.
10	He doesn't speak French.	او فرانسوی صحبت نمی‌کند.
10	We don't have a car.	ما ماشین نداریم.
10	Do you like tea?	آیا چای دوست داری؟
10	Does she work here?	آیا او اینجا کار می‌کند؟
10	Do they play tennis?	آیا آن‌ها تنیس بازی می‌کنند؟
10	Does he know your name?	آیا او اسم تو را می‌داند؟
10	Do you understand the question?	آیا سؤال را می‌فهمی؟
10	Why don't you come with us?	چرا با ما نمی‌آیی؟
10	Where does she live?	او کجا زندگی می‌کند؟
10	What do you do on weekends?	آخر هفته‌ها چه کار می‌کنی؟
10	Doesn't she have a brother?	آیا او برادر ندارد؟
10	How often do you exercise?	چند وقت یک‌بار ورزش می‌کنی؟
11	I am reading a book now.	من الان دارم کتاب می‌خوانم.
11	She is cooking dinner.	او دارد شام می‌پزد.
11	They are playing football.	آن‌ها دارند فوتبال بازی می‌کنند.
11	He is working in the garden.	او دارد در باغ کار می‌کند.
11	We are watching TV.	ما داریم تلویزیون تماشا می‌کنیم.
11	The baby is sleeping.	نوزاد دارد می‌خوابد.
11	I am not listening to music.	من به موسیقی گوش نمی‌دهم.
11	She isn't studying right now.	او همین حالا درس نمی‌خواند.
11	Are you working now?	آیا الان داری کار می‌کنی؟
11	Is she talking on the phone?	آیا او دارد با تلفن صحبت می‌کند؟
11	What are you doing?	چه کار می‌کنی؟
11	Why is he crying?	چرا او گریه می‌کند؟
11	They are moving to a new house this week.	آن‌ها این هفته به خانه جدیدی اسباب‌کشی می‌کنند.
11	I am meeting my friend tomorrow.	من فردا دوستم را می‌بینم.
11	She is always losing her keys.	او همیشه کلیدهایش را گم می‌کند.
12	I work in an office every day.	من هر روز در یک دفتر کار می‌کنم.
12	I am working from home this week.	من این هفته از خانه کار می‌کنم.
12	She usually drinks coffee.	او معمولاً قهوه می‌نوشد.
12	She is drinking tea right now.	او همین حالا دارد چای می‌نوشد.
12	They play tennis on Saturdays.	آن‌ها شنبه‌ها تنیس بازی می‌کنند.
12	They are playing tennis at the moment.	آن‌ها در این لحظه دارند تنیس بازی می‌کنند.
12	He never eats fast food.	او هرگز فست‌فود نمی‌خورد.
12	He is eating lunch now.	او الان دارد ناهار می‌خورد.
12	Water boils at 100°C.	آب در ۱۰۰ درجه می‌جوشد.
12	The water is boiling now.	آب الان دارد می‌جوشد.
12	I live in Tehran.	من در تهران زندگی می‌کنم.
12	I am living with my aunt this month.	من این ماه با خاله‌ام زندگی می‌کنم.
12	She always forgets her keys.	او همیشه کلیدهایش را فراموش می‌کند.
12	She is always forgetting her keys!	او همیشه کلیدهایش را فراموش می‌کند! (با لحن گلایه)
12	The train leaves at 8.	قطار ساعت ۸ حرکت می‌کند.
12	We are leaving for the airport now.	ما الان داریم به سمت فرودگاه حرکت می‌کنیم.
13	I watched TV last night.	من دیشب تلویزیون تماشا کردم.
13	She cleaned her room yesterday.	او دیروز اتاقش را تمیز کرد.
13	They played football last week.	آن‌ها هفته گذشته فوتبال بازی کردند.
13	He visited his grandmother on Friday.	او جمعه به دیدن مادربزرگش رفت.
13	We studied English for two hours.	ما دو ساعت انگلیسی خواندیم.
13	I went to the park yesterday.	من دیروز به پارک رفتم.
13	She bought a new dress last month.	او ماه گذشته یک پیراهن جدید خرید.
13	They ate dinner at a restaurant.	آن‌ها شام را در رستوران خوردند.
13	He saw his friend at the station.	او دوستش را در ایستگاه دید.
13	We took a taxi to the airport.	ما با تاکسی به فرودگاه رفتیم.
13	She wrote a long letter to me.	او یک نامه بلند برای من نوشت.
13	I met her three years ago.	من سه سال پیش او را ملاقات کردم.
13	He drove to the city last night.	او دیشب با ماشین به شهر رفت.
13	They came home very late.	آن‌ها خیلی دیر به خانه آمدند.
13	She didn't go to the party, but her sister did.	او به مهمانی نرفت، اما خواهرش رفت.
14	I didn't watch TV last night.	من دیشب تلویزیون تماشا نکردم.
14	She didn't come to the party.	او به مهمانی نیامد.
14	They didn't finish their homework.	آن‌ها تکلیفشان را تمام نکردند.
14	He didn't call me yesterday.	او دیروز به من زنگ نزد.
14	We didn't see the movie.	ما فیلم را ندیدیم.
14	Did you watch the game last night?	آیا دیشب بازی را تماشا کردی؟
14	Did she buy a new phone?	آیا او گوشی جدیدی خرید؟
14	Did they go to the market?	آیا آن‌ها به بازار رفتند؟
14	Did he pass the exam?	آیا او امتحان را قبول شد؟
14	Did you have breakfast this morning?	آیا امروز صبح صبحانه خوردی؟
14	Where did you go last weekend?	آخر هفته گذشته کجا رفتی؟
14	Why didn't she answer the phone?	چرا او به تلفن جواب نداد؟
14	What time did the train leave?	قطار چه ساعتی حرکت کرد؟
14	Didn't you hear the news?	آیا خبر را نشنیدی؟
14	Who did you meet at the airport?	در فرودگاه با چه کسی ملاقات کردی؟
15	I was reading a book at 9 PM.	من ساعت ۹ شب داشتم کتاب می‌خواندم.
15	She was cooking when I called her.	وقتی به او زنگ زدم، او داشت غذا می‌پخت.
15	They were playing football at 5 PM.	آن‌ها ساعت ۵ داشتند فوتبال بازی می‌کردند.
15	He was sleeping when the phone rang.	وقتی تلفن زنگ زد، او داشت می‌خوابید.
15	We were watching TV all evening.	ما تمام عصر داشتیم تلویزیون تماشا می‌کردیم.
15	I was not studying when you called.	وقتی زنگ زدی، من داشتم درس نمی‌خواندم.
15	She wasn't working yesterday at 10.	او دیروز ساعت ۱۰ داشت کار نمی‌کرد.
15	They weren't listening to the teacher.	آن‌ها به معلم گوش نمی‌دادند.
15	Were you sleeping at midnight?	آیا نیمه‌شب داشتی می‌خوابیدی؟
15	Was she cooking when you arrived?	وقتی رسیدی، آیا او داشت غذا می‌پخت؟
15	What were you doing at 8 PM?	ساعت ۸ شب چه کار می‌کردی؟
15	Why was he crying?	چرا او گریه می‌کرد؟
15	While I was walking home, it started to rain.	در حالی که داشتم به خانه می‌رفتم، باران شروع شد.
15	They were talking when the teacher entered.	وقتی معلم وارد شد، آن‌ها داشتند صحبت می‌کردند.
15	She was always losing her keys.	او همیشه کلیدهایش را گم می‌کرد.
16	I will call you tomorrow.	من فردا به تو زنگ می‌زنم.
16	She will help you with your homework.	او در تکلیفت به تو کمک می‌کند.
16	They will come to the party.	آن‌ها به مهمانی می‌آیند.
16	He will be here at 8.	او ساعت ۸ اینجا خواهد بود.
16	We will visit our grandparents next week.	ما هفته آینده به دیدن پدربزرگ و مادربزرگمان می‌رویم.
16	I won't forget your birthday.	من تولدت را فراموش نمی‌کنم.
16	She won't tell anyone your secret.	او راز تو را به هیچ‌کس نمی‌گوید.
16	They won't arrive before noon.	آن‌ها قبل از ظهر نمی‌رسند.
16	Will you come with us?	آیا با ما می‌آیی؟
16	Will she be at the meeting?	آیا او در جلسه خواهد بود؟
16	What will you do next summer?	تابستان آینده چه کار می‌کنی؟
16	I think it will rain tomorrow.	فکر می‌کنم فردا باران می‌بارد.
16	I promise I will help you.	قول می‌دهم به تو کمک کنم.
16	Will you please open the window?	لطفاً پنجره را باز می‌کنی؟
16	Maybe she will change her mind.	شاید او نظرش را عوض کند.
17	I am going to buy a new car.	من قصد دارم یک ماشین جدید بخرم.
17	She is going to study medicine.	او قصد دارد پزشکی بخواند.
17	They are going to move to Isfahan.	آن‌ها قصد دارند به اصفهان بروند.
17	He is going to start a new job.	او قصد دارد یک شغل جدید شروع کند.
17	We are going to visit the museum.	ما قصد داریم از موزه دیدن کنیم.
17	Look at those clouds! It is going to rain.	به آن ابرها نگاه کن! می‌خواهد باران ببارد.
17	I am not going to buy that expensive phone.	من قصد ندارم آن گوشی گران را بخرم.
17	She isn't going to come tonight.	او قصد ندارد امشب بیاید.
17	They aren't going to sell their house.	آن‌ها قصد ندارند خانه‌شان را بفروشند.
17	Are you going to travel this summer?	آیا قصد داری این تابستان سفر کنی؟
17	Is she going to invite her friends?	آیا او قصد دارد دوستانش را دعوت کند؟
17	What are you going to do after graduation?	بعد از فارغ‌التحصیلی چه کار می‌کنی؟
17	We are going to have dinner at a restaurant tonight.	ما امشب قصد داریم در رستوران شام بخوریم.
17	He is going to be a pilot.	او می‌خواهد خلبان شود.
17	Watch out! You are going to fall!	مراقب باش! می‌خواهی بیفتی!
18	I always drink water in the morning.	من همیشه صبح‌ها آب می‌نوشم.
18	She usually goes to bed early.	او معمولاً زود می‌خوابد.
18	They often visit their uncle.	آن‌ها اغلب به دیدن عمویشان می‌روند.
18	He sometimes plays chess.	او گاهی شطرنج بازی می‌کند.
18	We rarely eat out.	ما به‌ندرت بیرون غذا می‌خوریم.
18	She never tells lies.	او هرگز دروغ نمی‌گوید.
18	I have never been to Japan.	من هرگز به ژاپن نرفته‌ام.
18	He is always late for class.	او همیشه برای کلاس دیر می‌آید.
18	They are usually at home in the evening.	آن‌ها معمولاً عصرها در خانه هستند.
18	She can always find a solution.	او همیشه می‌تواند راه‌حلی پیدا کند.
18	I don't usually drink coffee at night.	من معمولاً شب‌ها قهوه نمی‌نوشم.
18	Does she often travel by train?	آیا او اغلب با قطار سفر می‌کند؟
18	We hardly ever watch TV.	ما به‌ندرت تلویزیون تماشا می‌کنیم.
18	He is never satisfied with his work.	او هرگز از کارش راضی نیست.
18	I have always wanted to learn French.	من همیشه می‌خواسته‌ام فرانسوی یاد بگیرم.
19	What is your name?	اسم تو چیست؟
19	Where do you live?	کجا زندگی می‌کنی؟
19	When does the class start?	کلاس چه زمانی شروع می‌شود؟
19	Who is that man?	آن مرد کیست؟
19	Why are you late?	چرا دیر کرده‌ای؟
19	How do you go to work?	چطور به سر کار می‌روی؟
19	How many students are in the class?	چند دانش‌آموز در کلاس هستند؟
19	How much does this book cost?	این کتاب چقدر قیمت دارد؟
19	Which color do you prefer?	کدام رنگ را ترجیح می‌دهی؟
19	Whose bag is this?	این کیف مال کیست؟
19	What time did you wake up?	چه ساعتی از خواب بیدار شدی؟
19	Where did they go last night?	آن‌ها دیشب کجا رفتند؟
19	Why didn't you call me?	چرا به من زنگ نزدی؟
19	How long have you lived here?	چه مدت اینجا زندگی کرده‌ای؟
19	Who did you talk to at the party?	در مهمانی با چه کسی صحبت کردی؟
20	Are you a student? — Yes, I am.	آیا دانش‌آموزی؟ — بله، هستم.
20	Is she at home? — No, she isn't.	آیا او در خانه است؟ — نه، نیست.
20	Do you like tea? — Yes, I do.	آیا چای دوست داری؟ — بله، دارم.
20	Does he work here? — No, he doesn't.	آیا او اینجا کار می‌کند؟ — نه، نمی‌کند.
20	Did they come yesterday? — Yes, they did.	آیا آن‌ها دیروز آمدند؟ — بله، آمدند.
20	Did you see the movie? — No, I didn't.	آیا فیلم را دیدی؟ — نه، ندیدم.
20	Can you swim? — Yes, I can.	آیا می‌توانی شنا کنی؟ — بله، می‌توانم.
20	Can she drive? — No, she can't.	آیا او می‌تواند رانندگی کند؟ — نه، نمی‌تواند.
20	Will you help me? — Yes, I will.	آیا به من کمک می‌کنی؟ — بله، کمک می‌کنم.
20	Will they arrive soon? — No, they won't.	آیا آن‌ها به‌زودی می‌رسند؟ — نه، نمی‌رسند.
20	Have you finished your work? — Yes, I have.	آیا کارت را تمام کرده‌ای؟ — بله، تمام کرده‌ام.
20	Has he left? — No, he hasn't.	آیا او رفته است؟ — نه، نرفته است.
20	Are you coming with us? — Yes, I am.	آیا با ما می‌آیی؟ — بله، می‌آیم.
20	Was it cold yesterday? — No, it wasn't.	آیا دیروز سرد بود؟ — نه، نبود.
20	Were they at the party? — Yes, they were.	آیا آن‌ها در مهمانی بودند؟ — بله، بودند.
21	She has a red car.	او یک ماشین قرمز دارد.
21	He is a tall man.	او یک مرد قدبلند است.
21	I bought a beautiful dress.	من یک پیراهن زیبا خریدم.
21	They live in a big house.	آن‌ها در یک خانه بزرگ زندگی می‌کنند.
21	We saw an old building.	ما یک ساختمان قدیمی دیدیم.
21	She has long black hair.	او موهای بلند مشکی دارد.
21	He bought a small wooden table.	او یک میز چوبی کوچک خرید.
21	The soup smells delicious.	سوپ بوی خوشایندی می‌دهد.
21	The music sounds relaxing.	موسیقی آرامش‌بخش به نظر می‌رسد.
21	She looks tired today.	او امروز خسته به نظر می‌رسد.
21	This is the most interesting book I have ever read.	این جالب‌ترین کتابی است که تا به حال خوانده‌ام.
21	He is an extremely intelligent student.	او یک دانش‌آموز فوق‌العاده باهوش است.
21	I felt happy when I heard the news.	وقتی خبر را شنیدم، خوشحال شدم.
21	The teacher seems very patient.	معلم خیلی صبور به نظر می‌رسد.
21	They gave us a really useful suggestion.	آن‌ها یک پیشنهاد واقعاً مفید به ما دادند.
22	She speaks English fluently.	او روان انگلیسی صحبت می‌کند.
22	He drives carefully.	او با احتیاط رانندگی می‌کند.
22	They worked hard all day.	آن‌ها تمام روز سخت کار کردند.
22	She smiled happily.	او با خوشحالی لبخند زد.
22	He answered the question correctly.	او به سؤال درست پاسخ داد.
22	The children played noisily.	بچه‌ها با سر و صدا بازی کردند.
22	She sings beautifully.	او زیبا آواز می‌خواند.
22	He explained the lesson clearly.	او درس را واضح توضیح داد.
22	They arrived late.	آن‌ها دیر رسیدند.
22	She ran quickly to catch the bus.	او سریع دوید تا به اتوبوس برسد.
22	He speaks very softly.	او خیلی آرام صحبت می‌کند.
22	They treated us kindly.	آن‌ها با ما مهربانانه رفتار کردند.
22	She did the test easily.	او آزمون را به‌راحتی انجام داد.
22	He looked at me angrily.	او با عصبانیت به من نگاه کرد.
22	She solved the problem surprisingly fast.	او مسئله را به‌طرز شگفت‌آوری سریع حل کرد.
23	This is my book.	این کتاب من است.
23	That is your car.	آن ماشین توست.
23	These are my friends.	این‌ها دوستان من هستند.
23	Those are their houses.	آن‌ها خانه‌های آن‌ها هستند.
23	This phone is new.	این گوشی جدید است.
23	That house is very old.	آن خانه خیلی قدیمی است.
23	These shoes are too small.	این کفش‌ها خیلی کوچک هستند.
23	Those trees are tall.	آن درخت‌ها بلند هستند.
23	What is this?	این چیست؟
23	What are those?	آن‌ها چیستند؟
23	Is this your bag?	آیا این کیف توست؟
23	Are those your keys?	آیا آن‌ها کلیدهای تو هستند؟
23	This is the best day of my life.	این بهترین روز زندگی من است.
23	That was a great movie.	آن فیلم عالی بود.
23	These problems are difficult to solve.	این مشکلات حل کردنشان سخت است.
24	I have some apples.	من چند سیب دارم.
24	Do you have any questions?	آیا سؤالی داری؟
24	She doesn't have any money.	او هیچ پولی ندارد.
24	There is no milk in the fridge.	هیچ شیری در یخچال نیست.
24	I need some help.	من کمی کمک نیاز دارم.
24	Is there any water left?	آیا آبی باقی مانده است؟
24	We have no time to waste.	ما هیچ وقتی برای تلف کردن نداریم.
24	Somebody is knocking at the door.	یک نفر دارد در می‌زند.
24	Is anybody home?	آیا کسی خانه است؟
24	Nobody knows the answer.	هیچ‌کس جواب را نمی‌داند.
24	I bought something for you.	من چیزی برای تو خریدم.
24	Did you see anything strange?	آیا چیز عجیبی دیدی؟
24	She said nothing about the problem.	او هیچ چیزی درباره مشکل نگفت.
24	Let's go somewhere quiet.	بیا جایی آرام برویم.
24	Have you been anywhere interesting lately?	اخیراً جای جالبی بوده‌ای؟
25	There is a book on the table.	یک کتاب روی میز وجود دارد.
25	There are two cats in the garden.	دو گربه در باغ وجود دارد.
25	There is some milk in the fridge.	کمی شیر در یخچال وجود دارد.
25	There are many students in the class.	دانش‌آموزان زیادی در کلاس وجود دارند.
25	Is there a bank near here?	آیا نزدیک اینجا بانکی وجود دارد؟
25	Are there any problems with the plan?	آیا مشکلی با این برنامه وجود دارد؟
25	There isn't any sugar left.	هیچ شکری باقی نمانده است.
25	There aren't enough chairs for everyone.	صندلی کافی برای همه وجود ندارد.
25	There was a big storm last night.	دیشب طوفان بزرگی بود.
25	There were many people at the concert.	افراد زیادی در کنسرت بودند.
25	There will be a meeting tomorrow.	فردا جلسه‌ای خواهد بود.
25	There has been an accident on the highway.	در بزرگراه تصادفی رخ داده است.
25	There must be a mistake.	باید اشتباهی وجود داشته باشد.
25	There seem to be several solutions.	به نظر می‌رسد چندین راه‌حل وجود دارد.
25	There used to be a cinema here.	قبلاً اینجا سینمایی وجود داشت.
26	The book is on the table.	کتاب روی میز است.
26	The cat is under the chair.	گربه زیر صندلی است.
26	The bank is next to the school.	بانک کنار مدرسه است.
26	She lives in Tehran.	او در تهران زندگی می‌کند.
26	The keys are in my bag.	کلیدها در کیف من هستند.
26	He is standing at the door.	او دم در ایستاده است.
26	The picture is on the wall.	تصویر روی دیوار است.
26	The pharmacy is between the bank and the bakery.	داروخانه بین بانک و نانوایی است.
26	She is sitting behind me.	او پشت سر من نشسته است.
26	The bus stop is in front of the school.	ایستگاه اتوبوس جلوی مدرسه است.
26	They walked across the street.	آن‌ها از خیابان عبور کردند.
26	The train went through the tunnel.	قطار از تونل عبور کرد.
26	He lives on the third floor.	او در طبقه سوم زندگی می‌کند.
26	The shop is around the corner.	مغازه دور گوشه است.
26	There is a bridge over the river.	یک پل روی رودخانه وجود دارد.
27	I wake up at 7 AM.	من ساعت ۷ صبح بیدار می‌شوم.
27	She was born in 1995.	او در سال ۱۹۹۵ متولد شد.
27	We will meet on Monday.	ما دوشنبه همدیگر را می‌بینیم.
27	He studies in the evening.	او عصرها درس می‌خواند.
27	They arrived at noon.	آن‌ها ظهر رسیدند.
27	I have lived here for five years.	من پنج سال است اینجا زندگی می‌کنم.
27	She has worked here since 2018.	او از سال ۲۰۱۸ اینجا کار می‌کند.
27	We will finish the project by Friday.	ما پروژه را تا جمعه تمام می‌کنیم.
27	He will be back in two hours.	او دو ساعت دیگر برمی‌گردد.
27	They usually go on holiday in summer.	آن‌ها معمولاً تابستان‌ها به تعطیلات می‌روند.
27	The meeting is at 3 PM on Tuesday.	جلسه ساعت ۳ بعدازظهر سه‌شنبه است.
27	I haven't seen her since last year.	من از سال گذشته او را ندیده‌ام.
27	During the exam, we couldn't talk.	در طول امتحان، نمی‌توانستیم صحبت کنیم.
27	She fell asleep during the movie.	او در طول فیلم خوابش برد.
27	By the time we arrived, the show had started.	تا وقتی ما رسیدیم، نمایش شروع شده بود.
28	I have finished my homework.	من تکلیفم را تمام کرده‌ام.
28	She has cleaned the kitchen.	او آشپزخانه را تمیز کرده است.
28	They have moved to a new house.	آن‌ها به خانه جدیدی اسباب‌کشی کرده‌اند.
28	He has lost his keys.	او کلیدهایش را گم کرده است.
28	We have seen this movie before.	ما قبلاً این فیلم را دیده‌ایم.
28	I haven't eaten anything today.	من امروز چیزی نخورده‌ام.
28	She hasn't called me yet.	او هنوز به من زنگ نزده است.
28	They haven't finished the project.	آن‌ها پروژه را تمام نکرده‌اند.
28	Have you ever been to Paris?	آیا تا به حال به پاریس رفته‌ای؟
28	Has he done his work?	آیا او کارش را انجام داده است؟
28	I have just arrived home.	من همین الان به خانه رسیده‌ام.
28	She has already left the office.	او قبلاً دفتر را ترک کرده است.
28	We haven't seen each other recently.	ما اخیراً همدیگر را ندیده‌ایم.
28	This is the best book I have ever read.	این بهترین کتابی است که تا به حال خوانده‌ام.
28	He has never told a lie.	او هرگز دروغ نگفته است.
29	I have lived here for ten years.	من ده سال است اینجا زندگی می‌کنم.
29	She has worked here for three months.	او سه ماه است اینجا کار می‌کند.
29	They have known each other for a long time.	آن‌ها مدت زیادی است همدیگر را می‌شناسند.
29	He has studied English for two years.	او دو سال است انگلیسی می‌خواند.
29	We have been friends for many years.	ما سال‌های زیادی است دوست هستیم.
29	I have known her since 2015.	من از سال ۲۰۱۵ او را می‌شناسم.
29	She has lived in this city since she was a child.	او از کودکی در این شهر زندگی کرده است.
29	They have been married since last year.	آن‌ها از سال گذشته ازدواج کرده‌اند.
29	He has worked here since January.	او از ژانویه اینجا کار کرده است.
29	We haven't seen him since Friday.	ما از جمعه او را ندیده‌ایم.
29	I have been busy since morning.	من از صبح مشغول بوده‌ام.
29	She has had this car since 2020.	او از سال ۲۰۲۰ این ماشین را داشته است.
29	How long have you worked for this company?	چه مدت برای این شرکت کار کرده‌ای؟
29	It has been raining for three hours.	سه ساعت است باران می‌بارد.
29	I haven't eaten since breakfast.	من از صبحانه چیزی نخورده‌ام.
30	I have been studying English for two hours.	من دو ساعت است انگلیسی می‌خوانم.
30	She has been working here since 2019.	او از سال ۲۰۱۹ اینجا کار می‌کند.
30	They have been playing football since 4 PM.	آن‌ها از ساعت ۴ فوتبال بازی می‌کنند.
30	He has been living in Tehran for five years.	او پنج سال است در تهران زندگی می‌کند.
30	It has been raining all day.	تمام روز باران می‌بارد.
30	I have not been feeling well lately.	من اخیراً حالم خوب نبوده است.
30	She hasn't been sleeping well recently.	او اخیراً خوب نمی‌خوابد.
30	Have you been waiting long?	آیا مدت زیادی است منتظر هستی؟
30	Has he been working on this project?	آیا او روی این پروژه کار می‌کند؟
30	What have you been doing since morning?	از صبح چه کار می‌کرده‌ای؟
30	My eyes are red because I have been reading all night.	چشمانم قرمز است چون تمام شب مطالعه کرده‌ام.
30	She has been learning French for six months.	او شش ماه است فرانسوی یاد می‌گیرد.
30	They have been arguing for an hour.	آن‌ها یک ساعت است بحث می‌کنند.
30	I have been thinking about you all day.	تمام روز به تو فکر کرده‌ام.
30	How long has it been snowing?	چه مدت است برف می‌بارد؟
31	I had finished my homework before dinner.	من تکلیفم را قبل از شام تمام کرده بودم.
31	She had left before I arrived.	او قبل از رسیدن من رفته بود.
31	They had already eaten when we got there.	وقتی ما رسیدیم، آن‌ها قبلاً غذا خورده بودند.
31	He had studied English before he moved to London.	او قبل از رفتن به لندن انگلیسی خوانده بود.
31	We had never seen such a beautiful place.	ما هرگز چنین جای زیبایی ندیده بودیم.
31	I hadn't finished the report when the boss called.	وقتی رئیس زنگ زد، من گزارش را تمام نکرده بودم.
31	She hadn't seen the movie before last night.	او قبل از دیشب فیلم را ندیده بود.
31	Had you ever visited Iran before 2020?	آیا قبل از ۲۰۲۰ تا به حال به ایران سفر کرده بودی؟
31	Had he left when you called?	وقتی زنگ زدی، آیا او رفته بود؟
31	The train had left by the time we arrived.	تا وقتی ما رسیدیم، قطار رفته بود.
31	I had been there once before.	من قبلاً یک بار آنجا بوده بودم.
31	She had just finished cooking when we arrived.	او تازه آشپزی را تمام کرده بود که ما رسیدیم.
31	By the time he was 20, he had visited five countries.	تا وقتی ۲۰ ساله شد، او به پنج کشور سفر کرده بود.
31	I had intended to call you, but I forgot.	من قصد داشتم به تو زنگ بزنم، اما فراموش کردم.
31	They had been married for ten years before they had a child.	آن‌ها قبل از بچه‌دار شدن ده سال ازدواج کرده بودند.
32	I will be studying at 8 PM tonight.	من امشب ساعت ۸ در حال درس خواندن خواهم بود.
32	She will be working when you arrive.	وقتی تو برسی، او در حال کار کردن خواهد بود.
32	They will be traveling to Europe next week.	آن‌ها هفته آینده در حال سفر به اروپا خواهند بود.
32	He will be waiting for you at the station.	او در ایستگاه منتظر تو خواهد بود.
32	We will be having dinner at 7.	ما ساعت ۷ در حال خوردن شام خواهیم بود.
32	I won't be working tomorrow.	من فردا در حال کار کردن نخواهم بود.
32	Will you be using the car tonight?	آیا امشب از ماشین استفاده خواهی کرد؟
32	What will you be doing at this time tomorrow?	فردا این موقع چه کار می‌کنی؟
32	By next month, I will have finished this course.	تا ماه آینده، من این دوره را تمام کرده‌ام.
32	She will have arrived by 6 PM.	او تا ساعت ۶ رسیده است.
32	They will have lived here for ten years by next summer.	تا تابستان آینده، آن‌ها ده سال است که اینجا زندگی می‌کنند.
32	By the time you arrive, I will have finished cooking.	تا وقتی تو برسی، من آشپزی را تمام کرده‌ام.
32	Will you have completed the project by Friday?	آیا تا جمعه پروژه را کامل کرده‌ای؟
32	I will not have finished the book by tomorrow.	من تا فردا کتاب را تمام نکرده‌ام.
32	She will have been working here for five years next month.	ماه آینده، او پنج سال است که اینجا کار کرده است.
33	I work in a bank.	من در یک بانک کار می‌کنم.
33	I am working on a new project this week.	من این هفته روی یک پروژه جدید کار می‌کنم.
33	I worked in a shop when I was a student.	من وقتی دانش‌آموز بودم در یک مغازه کار می‌کردم.
33	I was working when the power went out.	وقتی برق رفت، من در حال کار کردن بودم.
33	I have worked here for five years.	من پنج سال است اینجا کار می‌کنم.
33	I have been working since 8 AM.	من از ساعت ۸ صبح مشغول کار بوده‌ام.
33	I had worked there before I moved here.	من قبل از آمدن به اینجا آنجا کار کرده بودم.
33	I had been working for two hours when she called.	وقتی او زنگ زد، من دو ساعت بود که کار می‌کردم.
33	I will work on it tomorrow.	من فردا روی آن کار می‌کنم.
33	I am going to work on it next week.	من قصد دارم هفته آینده روی آن کار کنم.
33	I will be working at 10 AM tomorrow.	من فردا ساعت ۱۰ در حال کار کردن خواهم بود.
33	I will have finished by 5 PM.	من تا ساعت ۵ کار را تمام کرده‌ام.
33	She has already eaten.	او قبلاً غذا خورده است.
33	She had eaten before I arrived.	او قبل از رسیدن من غذا خورده بود.
33	By the time you come, we will have eaten.	تا وقتی تو بیایی، ما غذا را خورده‌ایم.
34	I can swim very well.	من خیلی خوب می‌توانم شنا کنم.
34	She can speak three languages.	او می‌تواند به سه زبان صحبت کند.
34	Can you help me, please?	آیا می‌توانی به من کمک کنی، لطفاً؟
34	I couldn't sleep last night.	من دیشب نتوانستم بخوابم.
34	When I was young, I could run very fast.	وقتی جوان بودم، می‌توانستم خیلی سریع بدوم.
34	Could you open the window?	آیا می‌توانی پنجره را باز کنی؟
34	It may rain tomorrow.	ممکن است فردا باران ببارد.
34	May I come in?	آیا ممکن است وارد شوم؟
34	She may not be at home now.	ممکن است او الان در خانه نباشد.
34	It might snow tonight.	ممکن است امشب برف ببارد.
34	He might not agree with us.	ممکن است او با ما موافق نباشد.
34	I might go to the cinema tonight.	ممکن است امشب به سینما بروم.
34	Can I use your phone?	آیا می‌توانم از تلفنت استفاده کنم؟
34	Could you please repeat that?	آیا می‌توانی لطفاً آن را تکرار کنی؟
34	She could have forgotten the meeting.	او ممکن است جلسه را فراموش کرده باشد.
35	I must finish this report today.	من باید امروز این گزارش را تمام کنم.
35	You must wear a seatbelt.	تو باید کمربند ایمنی ببندی.
35	We must not be late for the meeting.	ما نباید برای جلسه دیر برسیم.
35	I have to go to work early tomorrow.	من فردا باید زود به سر کار بروم.
35	She has to take her medicine every day.	او باید هر روز دارویش را بخورد.
35	Do you have to leave so soon?	آیا باید این‌قدر زود بروی؟
35	I don't have to work on Fridays.	من مجبور نیستم جمعه‌ها کار کنم.
35	You should see a doctor.	تو باید به پزشک مراجعه کنی.
35	She should study harder.	او باید سخت‌تر درس بخواند.
35	You shouldn't eat so much sugar.	تو نباید این‌قدر شکر بخوری.
35	We should leave now to catch the train.	ما باید الان برویم تا به قطار برسیم.
35	He must be very tired after that trip.	او بعد از آن سفر باید خیلی خسته باشد.
35	You don't have to come if you're busy.	اگر مشغولی، مجبور نیستی بیایی.
35	Students must not use their phones in class.	دانش‌آموزان نباید در کلاس از گوشی‌هایشان استفاده کنند.
35	Should we call her first?	آیا باید اول به او زنگ بزنیم؟
36	You should have called me.	تو باید به من زنگ می‌زدی.
36	She should have studied harder.	او باید سخت‌تر درس می‌خواند.
36	I shouldn't have eaten so much.	من نباید این‌قدر غذا می‌خوردم.
36	He could have passed the exam.	او می‌توانست امتحان را قبول شود.
36	They might have missed the bus.	ممکن است آن‌ها اتوبوس را از دست داده باشند.
36	She must have forgotten our appointment.	او حتماً قرارمان را فراموش کرده است.
36	He can't have finished so quickly.	او نمی‌تواند این‌قدر سریع تمام کرده باشد.
36	I would have helped you if you had asked.	اگر می‌خواستی، به تو کمک می‌کردم.
36	You needn't have bought anything.	لازم نبود چیزی بخری.
36	We could have taken a taxi instead.	ما می‌توانستیم به‌جایش تاکسی بگیریم.
36	She may have left her keys at work.	ممکن است او کلیدهایش را سر کار جا گذاشته باشد.
36	I should have listened to your advice.	من باید به نصیحت تو گوش می‌دادم.
36	He must have been very tired after the trip.	او بعد از سفر حتماً خیلی خسته بوده است.
36	They shouldn't have left without saying goodbye.	آن‌ها نباید بدون خداحافظی می‌رفتند.
36	You could have told me earlier.	تو می‌توانستی زودتر به من بگویی.
37	My car is faster than yours.	ماشین من از ماشین تو سریع‌تر است.
37	She is taller than her sister.	او از خواهرش قدبلندتر است.
37	This book is more interesting than that one.	این کتاب از آن یکی جالب‌تر است.
37	Today is hotter than yesterday.	امروز از دیروز گرم‌تر است.
37	He is the tallest boy in the class.	او قدبلندترین پسر کلاس است.
37	This is the most beautiful place I have ever seen.	این زیباترین جایی است که تا به حال دیده‌ام.
37	She is the best student in our school.	او بهترین دانش‌آموز مدرسه ماست.
37	That was the worst movie I have ever watched.	آن بدترین فیلمی بود که تا به حال دیده‌ام.
37	My house is bigger than yours.	خانه من از خانه تو بزرگ‌تر است.
37	English is easier than Chinese.	انگلیسی از چینی آسان‌تر است.
37	This is the least expensive option.	این کم‌هزینه‌ترین گزینه است.
37	The more you practice, the better you become.	هرچه بیشتر تمرین کنی، بهتر می‌شوی.
37	She is much more careful than her brother.	او خیلی بیشتر از برادرش مراقب است.
37	This is by far the most difficult exam.	این تا اینجا سخت‌ترین امتحان است.
37	He is the most talented musician I know.	او بااستعدادترین موسیقی‌دانی است که می‌شناسم.
38	She is as tall as her mother.	او به بلندی مادرش است.
38	This book is as interesting as that one.	این کتاب به جذابی آن یکی است.
38	My car is not as fast as yours.	ماشین من به سرعت ماشین تو نیست.
38	He doesn't run as quickly as his brother.	او به سرعت برادرش نمی‌دود.
38	This test was as difficult as the last one.	این آزمون به سختی آزمون قبلی بود.
38	Is Tehran as big as Istanbul?	آیا تهران به بزرگی استانبول است؟
38	She is not as patient as she seems.	او به صبوری که به نظر می‌رسد نیست.
38	I have as many books as you do.	من به اندازه تو کتاب دارم.
38	We don't have as much time as we thought.	ما به اندازه‌ای که فکر می‌کردیم وقت نداریم.
38	This restaurant is twice as expensive as the other one.	این رستوران دو برابر آن یکی گران است.
38	He speaks English as fluently as a native speaker.	او به روانی یک زبان‌مادر انگلیسی صحبت می‌کند.
38	The exam was not as hard as I expected.	امتحان به سختی که انتظار داشتم نبود.
38	She earns as much money as her husband.	او به اندازه شوهرش پول درمی‌آورد.
38	This problem is just as important as the other one.	این مشکل دقیقاً به اهمیت آن یکی است.
38	Fewer people came than we expected.	افراد کمتری از آنچه انتظار داشتیم آمدند.
39	I have many friends.	من دوستان زیادی دارم.
39	She doesn't have much time.	او وقت زیادی ندارد.
39	There is a lot of water in the pool.	آب زیادی در استخر وجود دارد.
39	We saw a lot of people at the mall.	ما افراد زیادی را در مرکز خرید دیدیم.
39	He has few close friends.	او دوستان نزدیک کمی دارد.
39	There is little milk left in the fridge.	شیر کمی در یخچال باقی مانده است.
39	How many books do you have?	چند کتاب داری؟
39	How much money do you need?	چقدر پول نیاز داری؟
39	I have a few questions about the lesson.	من چند سؤال درباره درس دارم.
39	She has a little experience in teaching.	او کمی تجربه در تدریس دارد.
39	There aren't many restaurants in this area.	رستوران‌های زیادی در این منطقه وجود ندارند.
39	We don't have much information about it.	ما اطلاعات زیادی درباره آن نداریم.
39	Very few students passed the exam.	دانش‌آموزان بسیار کمی در امتحان قبول شدند.
39	There is very little chance of rain today.	امروز شانس باران بسیار کم است.
39	A lot of time was wasted on that project.	زمان زیادی روی آن پروژه تلف شد.
40	I want to learn English.	من می‌خواهم انگلیسی یاد بگیرم.
40	She hopes to become a doctor.	او امیدوار است پزشک شود.
40	They decided to move to another city.	آن‌ها تصمیم گرفتند به شهر دیگری بروند.
40	We need to buy some groceries.	ما باید کمی خرید کنیم.
40	He promised to help me.	او قول داد به من کمک کند.
40	I forgot to lock the door.	من فراموش کردم در را قفل کنم.
40	She agreed to meet us at the station.	او موافقت کرد در ایستگاه ما را ببیند.
40	It's important to practice every day.	تمرین کردن هر روز مهم است.
40	I'm happy to see you again.	من خوشحالم که دوباره تو را می‌بینم.
40	He was too tired to drive home.	او خیلی خسته بود که به خانه رانندگی کند.
40	She is old enough to make her own decisions.	او به اندازه کافی بزرگ شده که خودش تصمیم بگیرد.
40	We went to the store to buy some bread.	ما به فروشگاه رفتیم تا نان بخریم.
40	I don't know what to do next.	من نمی‌دانم بعد چه کار کنم.
40	She seems to be very busy these days.	به نظر می‌رسد او این روزها خیلی مشغول است.
40	He is the first person to arrive.	او اولین کسی است که رسید.
41	Swimming is my favorite sport.	شنا کردن ورزش موردعلاقه من است.
41	I enjoy reading books.	من از کتاب خواندن لذت می‌برم.
41	She suggested going to the cinema.	او پیشنهاد داد به سینما برویم.
41	They finished painting the house.	آن‌ها رنگ کردن خانه را تمام کردند.
41	He avoids driving at night.	او از رانندگی در شب اجتناب می‌کند.
41	I don't mind waiting here.	من مشکلی با انتظار در اینجا ندارم.
41	She is interested in learning French.	او به یادگیری فرانسوی علاقه‌مند است.
41	We are looking forward to seeing you.	ما مشتاق دیدار تو هستیم.
41	He is good at playing chess.	او در شطرنج بازی کردن خوب است.
41	I can't help laughing at his jokes.	من نمی‌توانم از خنده به شوخی‌هایش خودداری کنم.
41	Reading is a good way to relax.	خواندن راه خوبی برای آرامش است.
41	She denied breaking the window.	او انکار کرد که پنجره را شکسته است.
41	Would you mind closing the door?	آیا اشکالی دارد در را ببندی؟
41	He apologized for being late.	او برای دیر رسیدن عذرخواهی کرد.
41	Learning a new language takes time.	یادگیری یک زبان جدید زمان می‌برد.
42	I stopped smoking last year.	من سال گذشته سیگار کشیدن را ترک کردم.
42	I stopped to smoke a cigarette.	من ایستادم تا سیگار بکشم.
42	She remembered to call her mother.	او یادش بود که به مادرش زنگ بزند.
42	She remembered calling her mother.	او به یاد آورد که به مادرش زنگ زده بود.
42	He forgot to lock the door.	او فراموش کرد در را قفل کند.
42	He forgot locking the door.	او فراموش کرد که در را قفل کرده بود.
42	I tried to open the jar, but I couldn't.	من تلاش کردم در ظرف را باز کنم، اما نتوانستم.
42	I tried opening the jar another way.	من راه دیگری را برای باز کردن ظرف امتحان کردم.
42	They went on talking for hours.	آن‌ها ساعت‌ها به صحبت کردن ادامه دادند.
42	They went on to talk about the next topic.	آن‌ها سپس به صحبت درباره موضوع بعدی پرداختند.
42	She regrets not studying harder.	او پشیمان است که سخت‌تر درس نخوانده است.
42	I regret to inform you that the meeting is canceled.	متأسفم که اطلاع دهم جلسه لغو شده است.
42	He needs to study for the exam.	او باید برای امتحان درس بخواند.
42	The car needs washing.	ماشین نیاز به شستن دارد.
42	She means to tell you the truth.	او قصد دارد حقیقت را به تو بگوید.
43	English is spoken all over the world.	انگلیسی در سراسر جهان صحبت می‌شود.
43	The office is cleaned every day.	دفتر هر روز تمیز می‌شود.
43	My car is being repaired right now.	ماشین من همین حالا در حال تعمیر است.
43	The report has been finished.	گزارش تمام شده است.
43	The house was built in 1990.	خانه در سال ۱۹۹۰ ساخته شد.
43	The cake was eaten by the children.	کیک توسط بچه‌ها خورده شد.
43	The letter was written by my grandmother.	نامه توسط مادربزرگم نوشته شد.
43	The streets were cleaned last night.	خیابان‌ها دیشب تمیز شدند.
43	The project had been completed before the deadline.	پروژه قبل از مهلت مقرر تمام شده بود.
43	This song is loved by everyone.	این آهنگ توسط همه دوست داشته می‌شود.
43	The window was broken by the storm.	پنجره توسط طوفان شکسته شد.
43	New employees are trained every month.	کارمندان جدید هر ماه آموزش می‌بینند.
43	The thief was caught by the police.	دزد توسط پلیس دستگیر شد.
43	Many accidents are caused by careless driving.	تصادفات زیادی به دلیل رانندگی بی‌احتیاط ایجاد می‌شوند.
43	The decision was made after a long discussion.	تصمیم بعد از بحث طولانی گرفته شد.
44	The homework will be checked tomorrow.	تکلیف فردا بررسی خواهد شد.
44	The new bridge is going to be built next year.	پل جدید قرار است سال آینده ساخته شود.
44	The meeting is being held right now.	جلسه همین حالا در حال برگزاری است.
44	The letter must be sent today.	نامه باید امروز فرستاده شود.
44	This problem can be solved easily.	این مشکل می‌تواند به‌راحتی حل شود.
44	The rules should be followed by everyone.	قوانین باید توسط همه رعایت شوند.
44	The work might be finished by tonight.	کار ممکن است تا امشب تمام شود.
44	The house has been sold.	خانه فروخته شده است.
44	The documents must have been lost.	مدارک حتماً گم شده‌اند.
44	The project will have been completed by next month.	پروژه تا ماه آینده کامل شده است.
44	She was given a prize for her work.	او برای کارش جایزه گرفت.
44	He is said to be very talented.	گفته می‌شود او بسیار بااستعداد است.
44	It is believed that the plan will succeed.	اعتقاد بر این است که این طرح موفق خواهد شد.
44	This song can't be forgotten.	این آهنگ را نمی‌توان فراموش کرد.
44	The car should have been repaired last week.	ماشین باید هفته گذشته تعمیر می‌شد.
45	If you heat water to 100°C, it boils.	اگر آب را به ۱۰۰ درجه برسانی، می‌جوشد.
45	If you mix red and yellow, you get orange.	اگر قرمز و زرد را با هم مخلوط کنی، نارنجی می‌شود.
45	If it rains, the ground gets wet.	اگر باران ببارد، زمین خیس می‌شود.
45	Plants die if they don't get enough water.	گیاهان اگر آب کافی نگیرند، می‌میرند.
45	If you don't sleep well, you feel tired.	اگر خوب نخوابی، خسته می‌شوی.
45	If I have time, I will call you.	اگر وقت داشته باشم، به تو زنگ می‌زنم.
45	If it rains tomorrow, we will stay home.	اگر فردا باران ببارد، ما در خانه می‌مانیم.
45	She will pass the exam if she studies hard.	او اگر سخت درس بخواند، امتحان را قبول می‌شود.
45	If you don't hurry, you will miss the train.	اگر عجله نکنی، قطار را از دست می‌دهی.
45	We will go to the beach if the weather is nice.	اگر هوا خوب باشد، ما به ساحل می‌رویم.
45	If he calls, tell him I'm busy.	اگر او زنگ زد، بگو من مشغولم.
45	I will help you if you need me.	اگر به من نیاز داشته باشی، کمک می‌کنم.
45	If you eat too much, you will feel sick.	اگر زیاد غذا بخوری، حالت بد می‌شود.
45	Unless you leave now, you will be late.	مگر اینکه الان بروی، دیر می‌کنی.
45	If she doesn't come, we will start without her.	اگر او نیاید، ما بدون او شروع می‌کنیم.
46	If I had more money, I would buy a new car.	اگر پول بیشتری داشتم، یک ماشین جدید می‌خریدم.
46	If she knew the answer, she would tell us.	اگر او جواب را می‌دانست، به ما می‌گفت.
46	If I were you, I would apologize.	اگر جای تو بودم، عذرخواهی می‌کردم.
46	If they lived closer, we would see them more often.	اگر آن‌ها نزدیک‌تر زندگی می‌کردند، بیشتر می‌دیدیمشان.
46	He would travel more if he had more free time.	او اگر وقت آزاد بیشتری داشت، بیشتر سفر می‌کرد.
46	If I spoke French, I would work in Paris.	اگر فرانسوی صحبت می‌کردم، در پاریس کار می‌کردم.
46	What would you do if you won the lottery?	اگر در قرعه‌کشی برنده می‌شدی چه کار می‌کردی؟
46	If it weren't so cold, we could go for a walk.	اگر این‌قدر سرد نبود، می‌توانستیم پیاده‌روی برویم.
46	She wouldn't be so tired if she went to bed earlier.	او اگر زودتر می‌خوابید، این‌قدر خسته نبود.
46	If I didn't have to work, I would join you.	اگر مجبور نبودم کار کنم، به شما ملحق می‌شدم.
46	I wish I had a bigger house.	ای کاش خانه بزرگ‌تری داشتم.
46	If he were more careful, he wouldn't make so many mistakes.	اگر او مراقب‌تر بود، این‌قدر اشتباه نمی‌کرد.
46	We would go to the concert if the tickets weren't so expensive.	اگر بلیت‌ها این‌قدر گران نبودند، به کنسرت می‌رفتیم.
46	If I could fly, I would visit you every day.	اگر می‌توانستم پرواز کنم، هر روز به دیدنت می‌آمدم.
46	Suppose you had a million dollars, what would you do?	فرض کن یک میلیون دلار داشتی، چه کار می‌کردی؟
47	If I had studied harder, I would have passed the exam.	اگر سخت‌تر درس خوانده بودم، امتحان را قبول شده بودم.
47	If she had left earlier, she wouldn't have missed the train.	اگر او زودتر رفته بود، قطار را از دست نداده بود.
47	If they had known about the party, they would have come.	اگر آن‌ها از مهمانی خبر داشتند، آمده بودند.
47	He would have helped you if you had asked him.	او اگر از او خواسته بودی، به تو کمک کرده بود.
47	If we had taken a taxi, we wouldn't have been late.	اگر تاکسی گرفته بودیم، دیر نکرده بودیم.
47	I wouldn't have said that if I had known the truth.	اگر حقیقت را می‌دانستم، آن را نمی‌گفتم.
47	If it hadn't rained, we would have gone to the park.	اگر باران نباریده بود، به پارک رفته بودیم.
47	She would have bought the dress if it had been cheaper.	او اگر پیراهن ارزان‌تر بود، آن را خریده بود.
47	If you had told me earlier, I could have helped.	اگر زودتر به من گفته بودی، می‌توانستم کمک کنم.
47	They wouldn't have lost the game if they had practiced more.	آن‌ها اگر بیشتر تمرین کرده بودند، بازی را نمی‌باختند.
47	If he had listened to his doctor, he wouldn't have gotten sick.	او اگر به پزشکش گوش داده بود، بیمار نمی‌شد.
47	I would have called you if I had had your number.	اگر شماره‌ات را داشتم، به تو زنگ زده بودم.
47	If we hadn't missed the bus, we would have arrived on time.	اگر اتوبوس را از دست نداده بودیم، به‌موقع رسیده بودیم.
47	She wouldn't have failed if she had studied more.	او اگر بیشتر درس خوانده بود، رد نمی‌شد.
47	If you had been more careful, the accident wouldn't have happened.	اگر مراقب‌تر بودی، تصادف نمی‌شد.
48	If I had studied medicine, I would be a doctor now.	اگر پزشکی خوانده بودم، الان دکتر بودم.
48	If she had taken the job, she would be living in London now.	اگر آن شغل را گرفته بود، الان در لندن زندگی می‌کرد.
48	If I were more organized, I wouldn't have missed the deadline.	اگر منظم‌تر بودم، مهلت را از دست نداده بودم.
48	If he hadn't broken his leg, he would be playing in the match today.	اگر پایش را نشکسته بود، امروز در مسابقه بازی می‌کرد.
48	If you had left earlier, you would be at home now.	اگر زودتر رفته بودی، الان در خانه بودی.
48	If I didn't love this city, I would have moved away years ago.	اگر این شهر را دوست نداشتم، سال‌ها پیش رفته بودم.
48	If she weren't so shy, she would have spoken at the meeting.	اگر او این‌قدر خجالتی نبود، در جلسه صحبت کرده بود.
48	If we had bought that house, we would be living there now.	اگر آن خانه را خریده بودیم، الان آنجا زندگی می‌کردیم.
48	If he had listened to me, he wouldn't be in trouble now.	اگر به من گوش داده بود، الان در دردسر نبود.
48	If I had more free time, I would have learned to play the piano.	اگر وقت آزاد بیشتری داشتم، پیانو نواختن یاد گرفته بودم.
48	If you had taken the medicine, you would feel better now.	اگر دارو را خورده بودی، الان حالت بهتر بود.
48	If they hadn't missed the flight, they would be in Paris now.	اگر پرواز را از دست نداده بودند، الان در پاریس بودند.
48	If I were you, I wouldn't have said that.	اگر جای تو بودم، آن را نمی‌گفتم.
48	If she had known about the meeting, she would be here now.	اگر او از جلسه خبر داشت، الان اینجا بود.
48	If we hadn't wasted so much time, we would have finished by now.	اگر این‌قدر وقت تلف نکرده بودیم، تا الان تمام کرده بودیم.
49	He said, "I am tired." → He said that he was tired.	او گفت: «من خسته‌ام.» → او گفت که خسته بود.
49	She said, "I like coffee." → She said that she liked coffee.	او گفت: «من قهوه دوست دارم.» → او گفت که قهوه دوست داشت.
49	They said, "We are going home." → They said that they were going home.	آن‌ها گفتند: «ما به خانه می‌رویم.» → آن‌ها گفتند که به خانه می‌رفتند.
49	He said, "I will call you." → He said that he would call me.	او گفت: «به تو زنگ می‌زنم.» → او گفت که به من زنگ می‌زد.
49	She said, "I have finished my work." → She said that she had finished her work.	او گفت: «کارم را تمام کرده‌ام.» → او گفت که کارش را تمام کرده بود.
49	He said, "I saw her yesterday." → He said that he had seen her the day before.	او گفت: «دیروز او را دیدم.» → او گفت که روز قبل او را دیده بود.
49	She said, "I can swim." → She said that she could swim.	او گفت: «می‌توانم شنا کنم.» → او گفت که می‌توانست شنا کند.
49	They said, "We must leave now." → They said that they had to leave then.	آن‌ها گفتند: «باید الان برویم.» → آن‌ها گفتند که باید آن موقع می‌رفتند.
49	He said, "I am working here." → He said that he was working there.	او گفت: «من اینجا کار می‌کنم.» → او گفت که آنجا کار می‌کرد.
49	She said, "I will help you tomorrow." → She said that she would help me the next day.	او گفت: «فردا به تو کمک می‌کنم.» → او گفت که روز بعد به من کمک می‌کرد.
49	He said, "I don't know the answer." → He said that he didn't know the answer.	او گفت: «جواب را نمی‌دانم.» → او گفت که جواب را نمی‌دانست.
49	She said, "I have been waiting for an hour." → She said that she had been waiting for an hour.	او گفت: «یک ساعت است منتظر هستم.» → او گفت که یک ساعت بود منتظر بود.
49	They said, "We will have finished by noon." → They said that they would have finished by noon.	آن‌ها گفتند: «تا ظهر تمام کرده‌ایم.» → آن‌ها گفتند که تا ظهر تمام کرده بودند.
49	He said, "I may come later." → He said that he might come later.	او گفت: «ممکن است بعداً بیایم.» → او گفت که ممکن بود بعداً بیاید.
49	She said, "I would like to visit Paris." → She said that she would like to visit Paris.	او گفت: «دوست دارم پاریس را ببینم.» → او گفت که دوست داشت پاریس را ببیند.
50	He asked, "Where do you live?" → He asked where I lived.	او پرسید: «کجا زندگی می‌کنی؟» → او پرسید کجا زندگی می‌کردم.
50	She asked, "What are you doing?" → She asked what I was doing.	او پرسید: «چه کار می‌کنی؟» → او پرسید چه کار می‌کردم.
50	They asked, "When will you arrive?" → They asked when I would arrive.	آن‌ها پرسیدند: «چه زمانی می‌رسی؟» → آن‌ها پرسیدند چه زمانی می‌رسیدم.
50	He asked, "Do you like tea?" → He asked if I liked tea.	او پرسید: «چای دوست داری؟» → او پرسید آیا چای دوست داشتم.
50	She asked, "Are you coming?" → She asked whether I was coming.	او پرسید: «می‌آیی؟» → او پرسید آیا می‌آمدم.
50	He asked, "Have you finished?" → He asked if I had finished.	او پرسید: «تمام کرده‌ای؟» → او پرسید آیا تمام کرده بودم.
50	The teacher said, "Open your books." → The teacher told us to open our books.	معلم گفت: «کتاب‌هایتان را باز کنید.» → معلم به ما گفت کتاب‌هایمان را باز کنیم.
50	She said, "Please help me." → She asked me to help her.	او گفت: «لطفاً به من کمک کن.» → او از من خواست به او کمک کنم.
50	He said, "Don't be late." → He told me not to be late.	او گفت: «دیر نکن.» → او به من گفت دیر نکنم.
50	She said, "Close the door." → She told him to close the door.	او گفت: «در را ببند.» → او به او گفت در را ببندد.
50	He asked, "Why are you sad?" → He asked why I was sad.	او پرسید: «چرا غمگینی؟» → او پرسید چرا غمگین بودم.
50	She asked, "How old are you?" → She asked how old I was.	او پرسید: «چند سال داری؟» → او پرسید چند سال داشتم.
50	They asked, "Can you drive?" → They asked if I could drive.	آن‌ها پرسیدند: «می‌توانی رانندگی کنی؟» → آن‌ها پرسیدند آیا می‌توانستم رانندگی کنم.
50	He said, "Don't touch that." → He warned me not to touch that.	او گفت: «به آن دست نزن.» → او به من هشدار داد به آن دست نزنم.
50	She said, "Let's go to the park." → She suggested going to the park.	او گفت: «بیا به پارک برویم.» → او پیشنهاد داد به پارک برویم.
51	The man who lives next door is a doctor.	مردی که کنار ما زندگی می‌کند دکتر است.
51	The book that I bought yesterday is very interesting.	کتابی که دیروز خریدم خیلی جالب است.
51	The girl who won the competition is my sister.	دختری که در مسابقه برنده شد خواهر من است.
51	This is the house where I was born.	این خانه‌ای است که در آن متولد شدم.
51	The car which is parked outside belongs to my father.	ماشینی که بیرون پارک شده مال پدرم است.
51	I know a person whose father is a famous actor.	من کسی را می‌شناسم که پدرش بازیگر معروفی است.
51	The movie that we watched last night was scary.	فیلمی که دیشب تماشا کردیم ترسناک بود.
51	The students who study hard usually pass.	دانش‌آموزانی که سخت درس می‌خوانند معمولاً قبول می‌شوند.
51	The restaurant where we had dinner was excellent.	رستورانی که در آن شام خوردیم عالی بود.
51	I have a friend who speaks five languages.	من دوستی دارم که به پنج زبان صحبت می‌کند.
51	The reason why he left is still unknown.	دلیلی که او رفت هنوز ناشناخته است.
51	The people who live in this area are very friendly.	افرادی که در این منطقه زندگی می‌کنند خیلی خوش‌برخورد هستند.
51	This is the best movie that I have ever seen.	این بهترین فیلمی است که تا به حال دیده‌ام.
51	The teacher whose class I attended was very knowledgeable.	معلمی که در کلاسش شرکت کردم خیلی دانا بود.
51	The day when we met was rainy.	روزی که ما ملاقات کردیم بارانی بود.
52	My brother, who lives in London, is a doctor.	برادر من، که در لندن زندگی می‌کند، دکتر است.
52	Tehran, which is the capital of Iran, is very crowded.	تهران، که پایتخت ایران است، خیلی شلوغ است.
52	My mother, who is 60, still works.	مادرم، که ۶۰ سال دارد، هنوز کار می‌کند.
52	The Eiffel Tower, which was built in 1889, is in Paris.	برج ایفل، که در سال ۱۸۸۹ ساخته شد، در پاریس است.
52	Ali, whose father is a teacher, is my best friend.	علی، که پدرش معلم است، بهترین دوست من است.
52	This book, which I bought last week, is very useful.	این کتاب، که هفته گذشته خریدم، خیلی مفید است.
52	My car, which is ten years old, still runs perfectly.	ماشین من، که ده ساله است، هنوز عالی کار می‌کند.
52	The meeting, which lasted two hours, was very productive.	جلسه، که دو ساعت طول کشید، خیلی سازنده بود.
52	Shakespeare, who wrote Hamlet, was a great playwright.	شکسپیر، که هملت را نوشت، نمایشنامه‌نویس بزرگی بود.
52	My sister, who lives in Shiraz, is coming to visit us.	خواهرم، که در شیراز زندگی می‌کند، دارد به دیدن ما می‌آید.
52	The museum, which we visited yesterday, was fascinating.	موزه، که دیروز بازدید کردیم، بسیار جذاب بود.
52	Our teacher, who has been teaching for 20 years, is retiring.	معلم ما، که ۲۰ سال تدریس کرده است، بازنشسته می‌شود.
52	This phone, which cost me a lot, broke after a week.	این گوشی، که برایم گران تمام شد، بعد از یک هفته خراب شد.
52	The company, whose CEO resigned, is facing problems.	شرکت، که مدیرعاملش استعفا داد، با مشکلاتی روبرو است.
52	My grandparents, who live in the countryside, love gardening.	پدربزرگ و مادربزرگم، که در روستا زندگی می‌کنند، عاشق باغبانی هستند.
53	She is afraid of spiders.	او از عنکبوت می‌ترسد.
53	I am interested in learning Spanish.	من به یادگیری اسپانیایی علاقه‌مندم.
53	He is good at mathematics.	او در ریاضیات خوب است.
53	They are proud of their son.	آن‌ها به پسرشان افتخار می‌کنند.
53	She is married to a doctor.	او با یک دکتر ازدواج کرده است.
53	I am tired of waiting.	من از انتظار خسته شده‌ام.
53	He is responsible for the project.	او مسئول پروژه است.
53	We are excited about the trip.	ما درباره سفر هیجان‌زده هستیم.
53	She is famous for her paintings.	او به خاطر نقاشی‌هایش مشهور است.
53	I depend on my parents for support.	من برای حمایت به والدینم وابسته‌ام.
53	She apologized for being late.	او برای دیر رسیدن عذرخواهی کرد.
53	He insisted on paying the bill.	او اصرار کرد صورت‌حساب را بپردازد.
53	They congratulated me on my success.	آن‌ها موفقیت من را تبریک گفتند.
53	I'm looking forward to seeing you.	من مشتاق دیدن تو هستم.
53	She is capable of solving this problem.	او قادر به حل این مشکل است.
54	I wake up at 7 every morning.	من هر صبح ساعت ۷ بیدار می‌شوم.
54	Please turn off the light.	لطفاً چراغ را خاموش کن.
54	Please turn the light off.	لطفاً چراغ را خاموش کن.
54	She picked up the phone quickly.	او سریع گوشی را برداشت.
54	She picked the phone up quickly.	او سریع گوشی را برداشت.
54	I ran into an old friend yesterday.	من دیروز به‌طور تصادفی دوست قدیمی‌ام را دیدم.
54	We need to figure out this problem.	ما باید این مشکل را حل کنیم.
54	Can you look after my cat this weekend?	آیا می‌توانی این آخر هفته از گربه من مراقبت کنی؟
54	He gave up smoking last year.	او سال گذشته سیگار کشیدن را ترک کرد.
54	They put off the meeting until next week.	آن‌ها جلسه را تا هفته آینده به تعویق انداختند.
54	I can't put up with this noise anymore.	من دیگر نمی‌توانم این سر و صدا را تحمل کنم.
54	She turned down the job offer.	او پیشنهاد شغل را رد کرد.
54	We need to find out what happened.	ما باید بفهمیم چه اتفاقی افتاده است.
54	He takes after his father.	او شبیه پدرش است.
54	Don't forget to take off your shoes.	فراموش نکن کفش‌هایت را دربیاوری.
55	I had my car repaired yesterday.	من دیروز ماشینم را تعمیر کردم (توسط دیگری).
55	She is having her hair cut tomorrow.	او فردا دارد موهایش را کوتاه می‌کند.
55	We need to get our house painted.	ما باید خانه‌مان را رنگ کنیم.
55	He got his phone fixed last week.	او هفته گذشته گوشی‌اش را تعمیر کرد.
55	I had my teeth checked by the dentist.	من دندان‌هایم را توسط دندانپزشک بررسی کردم.
55	They are getting their kitchen renovated.	آن‌ها دارند آشپزخانه‌شان را بازسازی می‌کنند.
55	She had her dress cleaned before the party.	او قبل از مهمانی پیراهنش را تمیز کرد.
55	We got our windows replaced last month.	ما ماه گذشته پنجره‌هایمان را تعویض کردیم.
55	He had his computer repaired at the shop.	او کامپیوترش را در مغازه تعمیر کرد.
55	I need to get my watch fixed.	من باید ساعت امسالم را تعمیر کنم.
55	She got her nails done for the wedding.	او برای عروسی ناخن‌هایش را انجام داد.
55	They had their garden redesigned by a professional.	آن‌ها باغشان را توسط یک متخصص بازطراحی کردند.
55	He got his hair washed at the salon.	او در سالن موهایش را شست.
55	We are having our photos taken tomorrow.	ما فردا داریم عکس‌هایمان را می‌گیریم.
55	I had my passport renewed before the trip.	من قبل از سفر پاسپورتم را تمدید کردم.
56	Close the door.	در را ببند.
56	Please sit down.	لطفاً بنشین.
56	Don't be late.	دیر نکن.
56	Open your books, please.	لطفاً کتاب‌هایتان را باز کنید.
56	Don't touch that!	به آن دست نزن!
56	Could you please help me?	آیا می‌توانید لطفاً به من کمک کنید؟
56	Would you mind opening the window?	آیا اشکالی دارد پنجره را باز کنید؟
56	Can I borrow your pen, please?	می‌توانم لطفاً خودکارت را قرض بگیرم؟
56	Would you like some tea?	آیا چای میل دارید؟
56	Do you think you could call me later?	فکر می‌کنی می‌توانی بعداً به من زنگ بزنی؟
56	Let's take a break.	بیایید استراحت کنیم.
56	Let's not waste time.	بیایید وقت تلف نکنیم.
56	Please don't smoke here.	لطفاً اینجا سیگار نکشید.
56	I was wondering if you could help me with this.	داشتم فکر می‌کردم آیا می‌توانید در این مورد به من کمک کنید.
56	Would it be possible to change the meeting time?	آیا امکانش هست زمان جلسه را تغییر دهیم؟
57	What a beautiful day!	چه روز زیبایی!
57	What a big house!	چه خانه بزرگی!
57	How nice of you!	چقدر از تو مهربانی!
57	How beautiful this garden is!	این باغ چقدر زیباست!
57	What an interesting book!	چه کتاب جالبی!
57	How quickly time flies!	زمان چقدر سریع می‌گذرد!
57	What a surprise!	چه غافلگیری‌ای!
57	How kind you are!	چقدر تو مهربانی!
57	What terrible weather!	چه هوای وحشتناکی!
57	How well she sings!	او چقدر خوب آواز می‌خواند!
57	What a lovely couple!	چه زوج دوست‌داشتنی‌ای!
57	How amazing that movie was!	آن فیلم چقدر شگفت‌انگیز بود!
57	I did enjoy that party!	من واقعاً از آن مهمانی لذت بردم!
57	It was really such a wonderful experience!	واقعاً یک تجربه فوق‌العاده بود!
57	Never have I seen such a beautiful sunset!	هرگز چنین غروب زیبایی ندیده‌ام!
58	Never have I seen such a beautiful place.	هرگز چنین جای زیبایی ندیده‌ام.
58	Rarely does she complain about anything.	او به‌ندرت درباره چیزی شکایت می‌کند.
58	Seldom have we witnessed such courage.	ما به‌ندرت چنین شجاعتی را دیده‌ایم.
58	Hardly had I arrived when it started raining.	به‌سختی رسیده بودم که باران شروع شد.
58	No sooner had he left than the phone rang.	به‌محض اینکه رفته بود، تلفن زنگ زد.
58	Not only did she finish first, but she also broke the record.	او نه تنها اول شد، بلکه رکورد را هم شکست.
58	Never before had they seen such a storm.	آن‌ها هرگز قبلاً چنین طوفانی ندیده بودند.
58	Little did I know that he was lying.	اصلاً نمی‌دانستم که او دروغ می‌گوید.
58	Only then did I realize my mistake.	تنها در آن لحظه بود که اشتباهم را فهمیدم.
58	Under no circumstances should you open this door.	تحت هیچ شرایطی نباید این در را باز کنی.
58	At no time did she lose her patience.	او هیچ‌وقت صبرش را از دست نداد.
58	So beautiful was the view that we stayed for hours.	منظره چنان زیبا بود که ساعت‌ها ماندیم.
58	Such was his anger that he couldn't speak.	خشم او چنان بود که نمی‌توانست صحبت کند.
58	On no account should you share this password.	به هیچ وجه نباید این رمز عبور را به اشتراک بگذاری.
58	Not until I got home did I notice the mistake.	تا زمانی که به خانه رسیدم، متوجه اشتباه نشدم.
59	It was my brother who broke the window.	این برادرم بود که پنجره را شکست.
59	It was in Tehran that we first met.	این در تهران بود که ما اولین بار همدیگر را دیدیم.
59	It was yesterday that she called me.	این دیروز بود که او به من زنگ زد.
59	It is English that she wants to learn.	این انگلیسی است که او می‌خواهد یاد بگیرد.
59	It was the teacher who helped me most.	این معلم بود که بیشترین کمک را به من کرد.
59	What I need is a good night's sleep.	چیزی که نیاز دارم یک خواب خوب شبانه است.
59	What she said surprised everyone.	چیزی که او گفت همه را شگفت‌زده کرد.
59	What we need is more time.	چیزی که ما نیاز داریم وقت بیشتری است.
59	All I want is a cup of tea.	تنها چیزی که می‌خواهم یک فنجان چای است.
59	The reason why I left was personal.	دلیلی که من رفتم شخصی بود.
59	It was not the money that mattered, but the friendship.	این پول نبود که مهم بود، بلکه دوستی بود.
59	It is his attitude that annoys me.	این نگرش اوست که مرا اذیت می‌کند.
59	What happened was that the car ran out of fuel.	چیزی که اتفاق افتاد این بود که ماشین بنزینش تمام شد.
59	It was not until midnight that he came home.	تا نیمه‌شب نبود که او به خانه آمد.
59	The person who told me the news was Ali.	کسی که خبر را به من گفت علی بود.
60	"Are you coming?" — "Yes, I am."	«می‌آیی؟» — «بله، می‌آیم.»
60	"Do you like it?" — "Yes, I do."	«دوستش داری؟» — «بله، دارم.»
60	"Will you help me?" — "I'll try."	«کمکم می‌کنی؟» — «تلاش می‌کنم.»
60	"Did you see the movie?" — "No, I didn't."	«فیلم را دیدی؟» — «نه، ندیدم.»
60	"Can you swim?" — "Of course I can."	«می‌توانی شنا کنی؟» — «البته که می‌توانم.»
60	"Who told you?" — "John did."	«چه کسی به تو گفت؟» — «جان گفت.»
60	"I love pizza." — "So do I."	«من پیتزا دوست دارم.» — «من هم همین‌طور.»
60	"I don't like coffee." — "Neither do I."	«من قهوه دوست ندارم.» — «من هم همین‌طور.»
60	"She is a doctor." — "Is she?"	«او دکتر است.» — «آیا هست؟»
60	"He passed the exam." — "Did he?"	«او در امتحان قبول شد.» — «آیا شد؟»
60	"Would you like some cake?" — "I'd love some."	«کمی کیک میل داری؟» — «خیلی دوست دارم.»
60	"Can you help me?" — "I'm afraid I can't."	«می‌توانی کمکم کنی؟» — «متأسفانه نمی‌توانم.»
60	"I think she's right." — "I think so too."	«فکر می‌کنم او درست می‌گوید.» — «من هم همین فکر را می‌کنم.»
60	"Will it rain?" — "I hope not."	«باران می‌بارد؟» — «امیدوارم نبارد.»
60	"Are you tired?" — "Not really."	«خسته‌ای؟» — «نه واقعاً.»
61	The man standing at the door is my uncle.	مردی که دم در ایستاده عموی من است.
61	The girl sitting next to me is my sister.	دختری که کنار من نشسته خواهر من است.
61	The book lying on the table is mine.	کتابی که روی میز افتاده مال من است.
61	Having finished his homework, he went out.	بعد از تمام کردن تکلیفش، بیرون رفت.
61	Walking down the street, I met an old friend.	در حال قدم زدن در خیابان، دوست قدیمی‌ام را دیدم.
61	The people waiting for the bus are getting impatient.	افرادی که منتظر اتوبوس هستند بی‌تاب می‌شوند.
61	Not knowing what to do, she called her mother.	چون نمی‌دانست چه کار کند، به مادرش زنگ زد.
61	The car parked outside belongs to my neighbor.	ماشینی که بیرون پارک شده مال همسایه من است.
61	Having lived in Paris for years, she speaks French fluently.	چون سال‌ها در پاریس زندگی کرده بود، روان فرانسوی صحبت می‌کند.
61	The letter written by my grandfather is very valuable.	نامه‌ای که توسط پدربزرگم نوشته شده خیلی ارزشمند است.
61	Feeling tired, I went to bed early.	چون احساس خستگی می‌کردم، زود خوابیدم.
61	The children playing in the garden are my nephews.	بچه‌هایی که در باغ بازی می‌کنند خواهرزاده‌های من هستند.
61	Having been warned about the storm, they stayed home.	چون درباره طوفان هشدار گرفته بودند، در خانه ماندند.
61	The food prepared by my mother was delicious.	غذایی که توسط مادرم آماده شده بود خوشمزه بود.
61	Surprised by the news, she couldn't say a word.	از شنیدن خبر شگفت‌زده شده بود و نمی‌توانست کلمه‌ای بگوید.
62	I suggest that he go to the doctor.	من پیشنهاد می‌کنم که او به پزشک برود.
62	It is essential that she be present at the meeting.	ضروری است که او در جلسه حاضر باشد.
62	The doctor recommended that he rest for a week.	پزشک توصیه کرد که او یک هفته استراحت کند.
62	It is important that everyone arrive on time.	مهم است که همه به‌موقع برسند.
62	I insist that he apologize immediately.	من اصرار دارم که او فوراً عذرخواهی کند.
62	The teacher demanded that the students be quiet.	معلم خواستار شد که دانش‌آموزان ساکت باشند.
62	It is necessary that we take action now.	لازم است که ما الان اقدام کنیم.
62	She requested that the meeting be postponed.	او درخواست کرد که جلسه به تعویق بیفتد.
62	If I were you, I would accept the offer.	اگر جای تو بودم، پیشنهاد را می‌پذیرفتم.
62	If she were here, she would know what to do.	اگر او اینجا بود، می‌دانست چه کار کند.
62	I wish I were taller.	ای کاش قدبلندتر بودم.
62	He talks as if he knew everything.	او طوری صحبت می‌کند که انگار همه چیز را می‌داند.
62	It is crucial that the report be submitted by Friday.	حیاتی است که گزارش تا جمعه ارسال شود.
62	The manager proposed that we start the project next month.	مدیر پیشنهاد داد که ما پروژه را ماه آینده شروع کنیم.
62	God bless you!	خدا تو را برکت دهد!
63	She goes to school every day.	او هر روز به مدرسه می‌رود.
63	They play football on weekends.	آن‌ها آخر هفته‌ها فوتبال بازی می‌کنند.
63	The dog barks at strangers.	سگ به غریبه‌ها پارس می‌کند.
63	The dogs bark at strangers.	سگ‌ها به غریبه‌ها پارس می‌کنند.
63	My brother and I are good friends.	من و برادرم دوستان خوبی هستیم.
63	Everyone in the class has a book.	همه در کلاس یک کتاب دارند.
63	Each of the students was given a prize.	به هر یک از دانش‌آموزان جایزه‌ای داده شد.
63	Neither of the answers is correct.	هیچ‌کدام از جواب‌ها درست نیست.
63	The news is very surprising.	خبر خیلی شگفت‌انگیز است.
63	Mathematics is my favorite subject.	ریاضیات درس موردعلاقه من است.
63	The police are investigating the case.	پلیس در حال بررسی پرونده است.
63	Ten kilometers is a long distance to walk.	ده کیلومتر مسافت طولانی برای پیاده‌روی است.
63	One of my friends lives in London.	یکی از دوستان من در لندن زندگی می‌کند.
63	The number of students has increased.	تعداد دانش‌آموزان افزایش یافته است.
63	A number of people were waiting outside.	تعدادی از افراد بیرون منتظر بودند.
64	I was tired, so I went to bed early.	من خسته بودم، بنابراین زود خوابیدم.
64	She studied hard, and she passed the exam.	او سخت درس خواند و در امتحان قبول شد.
64	He didn't come because he was sick.	او نیامد چون مریض بود.
64	Although it was raining, we went for a walk.	هرچند باران می‌بارید، ما برای پیاده‌روی رفتیم.
64	She was tired, but she kept working.	او خسته بود، اما به کارش ادامه داد.
64	I will call you when I arrive.	وقتی برسم به تو زنگ می‌زنم.
64	We stayed home because of the storm.	ما به خاطر طوفان در خانه ماندیم.
64	He works hard in order to support his family.	او سخت کار می‌کند تا خانواده‌اش را حمایت کند.
64	She spoke loudly so that everyone could hear her.	او بلند صحبت کرد تا همه بتوانند او را بشنوند.
64	Unless you hurry, you will miss the bus.	مگر اینکه عجله کنی، اتوبوس را از دست می‌دهی.
64	Neither he nor his brother was at home.	نه او و نه برادرش در خانه نبودند.
64	Both my sister and my brother are doctors.	هم خواهرم و هم برادرم دکتر هستند.
64	I like both tea and coffee.	من هم چای دوست دارم و هم قهوه.
64	She is not only intelligent but also hardworking.	او نه تنها باهوش است بلکه سخت‌کوش هم هست.
64	While I was cooking, she was cleaning.	در حالی که من آشپزی می‌کردم، او تمیزکاری می‌کرد.
65	All the students passed the exam.	همه دانش‌آموزان در امتحان قبول شدند.
65	Both of my parents are teachers.	هر دو والدین من معلم هستند.
65	Neither of the answers was correct.	هیچ‌کدام از جواب‌ها درست نبود.
65	Each student received a certificate.	هر دانش‌آموز یک گواهی دریافت کرد.
65	Every child needs love and attention.	هر کودکی به عشق و توجه نیاز دارد.
65	Most people enjoy traveling.	بیشتر افراد از سفر لذت می‌برند.
65	Some of the water was wasted.	بخشی از آب هدر رفت.
65	None of my friends came to the party.	هیچ‌کدام از دوستانم به مهمانی نیامدند.
65	Either of these options works for me.	هر کدام از این گزینه‌ها برای من مناسب است.
65	Several people were waiting outside.	چندین نفر بیرون منتظر بودند.
65	The whole class was excited about the trip.	تمام کلاس درباره سفر هیجان‌زده بودند.
65	Half of the cake was eaten.	نصف کیک خورده شد.
65	All of the information was useful.	تمام اطلاعات مفید بود.
65	Few of the students had read the book.	تعداد کمی از دانش‌آموزان کتاب را خوانده بودند.
65	I have enough money to buy the ticket.	من به اندازه کافی پول برای خرید بلیت دارم.
66	A few friends came to visit me.	چند دوست به دیدن من آمدند.
66	Few people understand this theory.	افراد کمی این نظریه را می‌فهمند.
66	I have a little time to help you.	من کمی وقت دارم که به تو کمک کنم.
66	There is little hope of finding survivors.	امید کمی برای یافتن بازماندگان وجود دارد.
66	Only a few students passed the test.	فقط تعداد کمی از دانش‌آموزان در آزمون قبول شدند.
66	Few of us knew the truth.	تعداد کمی از ما حقیقت را می‌دانستیم.
66	She has a little experience in teaching.	او کمی تجربه در تدریس دارد.
66	Little is known about this ancient civilization.	اطلاعات کمی درباره این تمدن باستانی وجود دارد.
66	There are a few apples left in the basket.	چند سیب در سبد باقی مانده است.
66	Very few people attended the meeting.	افراد بسیار کمی در جلسه شرکت کردند.
66	I need a little more time to finish.	من کمی وقت بیشتر برای تمام کردن نیاز دارم.
66	There is little difference between the two options.	تفاوت کمی بین دو گزینه وجود دارد.
66	A few of my colleagues are coming to dinner.	چند نفر از همکارانم برای شام می‌آیند.
66	Few countries have such a rich history.	کشورهای کمی چنین تاریخ غنی دارند.
66	She showed little interest in the subject.	او علاقه کمی به موضوع نشان داد.
67	She must be at home; the lights are on.	او حتماً در خانه است؛ چراغ‌ها روشن‌اند.
67	He may be working late tonight.	ممکن است او امشب دیر کار کند.
67	They might come to the party later.	ممکن است آن‌ها بعداً به مهمانی بیایند.
67	This could be the solution to our problem.	این می‌تواند راه‌حل مشکل ما باشد.
67	It can't be true; I don't believe it.	نمی‌شود درست باشد؛ باور نمی‌کنم.
67	She should be here by now.	او باید تا الان اینجا باشد.
67	He will probably call you tomorrow.	او احتمالاً فردا به تو زنگ می‌زند.
67	There is no doubt that she is talented.	هیچ شکی نیست که او بااستعداد است.
67	It is likely that they will win the game.	احتمال دارد آن‌ها بازی را ببرند.
67	I'm certain that he is telling the truth.	من مطمئنم که او حقیقت را می‌گوید.
67	Perhaps she forgot about the meeting.	شاید او جلسه را فراموش کرده است.
67	There is a possibility that it will snow.	احتمال دارد برف ببارد.
67	He is definitely the best candidate.	او قطعاً بهترین کاندیداست.
67	It seems that they have already left.	به نظر می‌رسد آن‌ها قبلاً رفته‌اند.
67	She must have missed the train.	او حتماً قطار را از دست داده است.
68	If I had known, I would have told you.	اگر می‌دانستم، به تو می‌گفتم.
68	Had I known, I would have told you.	اگر می‌دانستم، به تو می‌گفتم.
68	If she were here, she would help us.	اگر او اینجا بود، به ما کمک می‌کرد.
68	Were she here, she would help us.	اگر او اینجا بود، به ما کمک می‌کرد.
68	If you should need help, call me.	اگر احیاناً کمک نیاز داشتی، به من زنگ بزن.
68	Should you need help, call me.	اگر احیاناً کمک نیاز داشتی، به من زنگ بزن.
68	If he had studied harder, he would have passed.	اگر سخت‌تر درس خوانده بود، قبول شده بود.
68	Had he studied harder, he would have passed.	اگر سخت‌تر درس خوانده بود، قبول شده بود.
68	If I were to win the lottery, I would travel the world.	اگر برنده قرعه‌کشی می‌شدم، به دور دنیا سفر می‌کردم.
68	Were I to win the lottery, I would travel the world.	اگر برنده قرعه‌کشی می‌شدم، به دور دنیا سفر می‌کردم.
68	If it hadn't been for your help, I would have failed.	اگر کمک تو نبود، شکست خورده بودم.
68	Had it not been for your help, I would have failed.	اگر کمک تو نبود، شکست خورده بودم.
68	If she should arrive early, ask her to wait.	اگر احیاناً زود رسید، از او بخواه صبر کند.
68	Should they call, tell them I'm busy.	اگر احیاناً زنگ زدند، بگو من مشغولم.
68	Had we left earlier, we wouldn't have missed the flight.	اگر زودتر حرکت کرده بودیم، پرواز را از دست نداده بودیم.
69	The decision was made after long discussions.	تصمیم بعد از بحث‌های طولانی گرفته شد.
69	The implementation of the new policy will begin next month.	اجرای سیاست جدید ماه آینده آغاز می‌شود.
69	His arrival surprised everyone.	ورود او همه را شگفت‌زده کرد.
69	The development of technology has changed our lives.	توسعه فناوری زندگی ما را تغییر داده است.
69	The improvement in air quality is noticeable.	بهبود کیفیت هوا قابل توجه است.
69	Their refusal to cooperate caused problems.	امتناع آن‌ها از همکاری مشکلاتی ایجاد کرد.
69	The construction of the bridge took three years.	ساخت پل سه سال طول کشید.
69	The analysis of the data revealed important patterns.	تحلیل داده‌ها الگوهای مهمی را نشان داد.
69	The increase in prices has affected many families.	افزایش قیمت‌ها بسیاری از خانواده‌ها را تحت تأثیر قرار داده است.
69	The reduction of waste is essential for the environment.	کاهش زباله برای محیط‌زیست ضروری است.
69	The government's decision to raise taxes was unpopular.	تصمیم دولت به افزایش مالیات‌ها محبوب نبود.
69	The introduction of new regulations caused confusion.	معرفی مقررات جدید سردرگمی ایجاد کرد.
69	The completion of the project was delayed due to bad weather.	تکمیل پروژه به دلیل هوای بد به تعویق افتاد.
69	The expansion of the company into foreign markets was successful.	گسترش شرکت به بازارهای خارجی موفق بود.
69	The failure of the negotiations led to a strike.	شکست مذاکرات به اعتصاب منجر شد.
70	She likes reading, writing, and painting.	او کتاب خواندن، نوشتن و نقاشی کردن را دوست دارد.
70	He is smart, hardworking, and honest.	او باهوش، سخت‌کوش و صادق است.
70	We need to eat well, sleep enough, and exercise regularly.	ما باید خوب بخوریم، کافی بخوابیم و منظم ورزش کنیم.
70	The job requires patience, creativity, and attention to detail.	این شغل به صبر، خلاقیت و توجه به جزئیات نیاز دارد.
70	She enjoys swimming in the sea, hiking in the mountains, and camping in the forest.	او از شنا در دریا، پیاده‌روی در کوه و کمپینگ در جنگل لذت می‌برد.
70	The movie was exciting, funny, and touching.	فیلم هیجان‌انگیز، خنده‌دار و تأثیرگذار بود.
70	He wants to study law, find a good job, and buy a house.	او می‌خواهد حقوق بخواند، شغل خوبی پیدا کند و خانه بخرد.
70	The teacher told us to sit down, open our books, and listen carefully.	معلم به ما گفت بنشینیم، کتاب‌هایمان را باز کنیم و با دقت گوش دهیم.
70	This policy is not only fair but also practical.	این سیاست نه تنها عادلانه بلکه عملی هم هست.
70	She is both intelligent and kind.	او هم باهوش است و هم مهربان.
70	The company values honesty, teamwork, and innovation.	شرکت برای صداقت، کار تیمی و نوآوری ارزش قائل است.
70	We spent the day sightseeing, shopping, and dining out.	ما روز را به بازدید از مکان‌ها، خرید و غذا خوردن بیرون گذراندیم.
70	He was either too tired or too lazy to finish the work.	او یا خیلی خسته بود یا خیلی تنبل که کار را تمام کند.
70	The report was clear, concise, and well-organized.	گزارش واضح، مختصر و منظم بود.
70	She told us where to go, what to bring, and when to arrive.	او به ما گفت کجا برویم، چه بیاوریم و چه زمانی برسیم.
71	I bought apples, oranges, and bananas.	من سیب، پرتقال و موز خریدم.
71	She was tired, but she kept working.	او خسته بود، اما به کارش ادامه داد.
71	However, we decided not to go.	با این حال، ما تصمیم گرفتیم نرویم.
71	Tehran, the capital of Iran, is a big city.	تهران، پایتخت ایران، شهر بزرگی است.
71	He said, "I will come tomorrow."	او گفت: «فردا می‌آیم.»
71	We visited three cities: Tehran, Isfahan, and Shiraz.	ما از سه شهر بازدید کردیم: تهران، اصفهان و شیراز.
71	It was raining; therefore, we stayed home.	باران می‌بارید؛ بنابراین، ما در خانه ماندیم.
71	She likes coffee; her brother prefers tea.	او قهوه دوست دارد؛ برادرش چای را ترجیح می‌دهد.
71	There are two reasons for this: cost and time.	دو دلیل برای این وجود دارد: هزینه و زمان.
71	My sister, who lives in London, is visiting us.	خواهرم، که در لندن زندگی می‌کند، دارد به دیدن ما می‌آید.
71	He was born in 1985, not 1984.	او در سال ۱۹۸۵ متولد شد، نه ۱۹۸۴.
71	The recipe requires sugar, flour, eggs, and butter.	دستور غذا نیاز به شکر، آرد، تخم‌مرغ و کره دارد.
71	We need to act now; otherwise, it will be too late.	ما باید الان اقدام کنیم؛ وگرنه خیلی دیر می‌شود.
71	The results were as follows: first, she won; second, he came third.	نتایج به شرح زیر بودند: اول، او برنده شد؛ دوم، او سوم شد.
71	In conclusion, the project was a great success.	در نتیجه، پروژه موفقیت بزرگی بود.
72	I don't often go to the cinema.	من اغلب به سینما نمی‌روم.
72	Often, I don't go to the cinema.	اغلب، من به سینما نمی‌روم.
72	She only eats vegetables.	او فقط سبزیجات می‌خورد.
72	Only she eats vegetables.	فقط او سبزیجات می‌خورد.
72	He almost fell down the stairs.	او تقریباً از پله‌ها افتاد.
72	Almost everyone came to the party.	تقریباً همه به مهمانی آمدند.
72	I really don't like this movie.	من واقعاً این فیلم را دوست ندارم.
72	I don't really like this movie.	من این فیلم را خیلی دوست ندارم.
72	She always arrives late.	او همیشه دیر می‌رسد.
72	She arrives always late.	او همیشه دیر می‌رسد. (تأکید بر «همیشه»)
72	They usually don't eat meat.	آن‌ها معمولاً گوشت نمی‌خورند.
72	They don't usually eat meat.	آن‌ها معمولاً گوشت نمی‌خورند.
72	Even he didn't know the answer.	حتی او هم جواب را نمی‌دانست.
72	He didn't even know the answer.	او حتی جواب را هم نمی‌دانست.
72	She completely misunderstood my question.	او سؤالم را کاملاً اشتباه فهمید.
73	It is important to exercise regularly.	ورزش کردن منظم مهم است.
73	It was surprising that she didn't come.	تعجب‌آور بود که او نیامد.
73	It seems that he is very busy.	به نظر می‌رسد او خیلی مشغول است.
73	It is said that the company will close.	گفته می‌شود شرکت بسته خواهد شد.
73	It is believed that the ancient city was destroyed by an earthquake.	اعتقاد بر این است که شهر باستانی توسط زلزله نابود شد.
73	It is necessary to follow the safety rules.	رعایت قوانین ایمنی ضروری است.
73	It is difficult to learn a new language in a short time.	یادگیری یک زبان جدید در زمان کوتاه سخت است.
73	It appears that they have already left.	به نظر می‌رسد آن‌ها قبلاً رفته‌اند.
73	It is likely that the prices will go up.	احتمال دارد قیمت‌ها بالا بروند.
73	It was clear that she was upset.	مشخص بود که او ناراحت است.
73	It is a pity that you can't come.	حیف است که نمی‌توانی بیایی.
73	It doesn't matter what others think.	مهم نیست دیگران چه فکر می‌کنند.
73	It is no use crying over spilt milk.	گریه کردن برای شیر ریخته بی‌فایده است.
73	It is worth reading this book.	ارزش خواندن این کتاب را دارد.
73	It was the best decision I have ever made.	این بهترین تصمیمی بود که تا به حال گرفته‌ام.
74	Hey, what's up? (گفتاری)	سلام، چه خبر؟
74	Hello, how are you? (خنثی)	سلام، حال شما چطور است؟
74	Good morning. How do you do? (رسمی)	صبح بخیر. از آشنایی با شما خوشوقتم.
74	I wanna go home. (گفتاری)	من می‌خوام برم خونه.
74	I want to go home. (خنثی)	من می‌خواهم به خانه بروم.
74	I wish to return home. (رسمی)	مایلم به منزل بازگردم.
74	Kids love this game. (گفتاری)	بچه‌ها این بازی را دوست دارن.
74	Children enjoy this game. (خنثی)	کودکان از این بازی لذت می‌برند.
74	It is highly recommended that participants remain seated. (رسمی)	اکیداً توصیه می‌شود که شرکت‌کنندگان در جای خود بنشینند.
74	Can you gimme a hand? (گفتاری)	می‌تونی یه کمکی بهم کنی؟
74	Could you give me a hand? (خنثی)	آیا می‌توانی به من کمک کنی؟
74	I would appreciate your assistance. (رسمی)	از کمک شما سپاسگزار خواهم بود.
74	That movie was super cool! (گفتاری)	اون فیلم خیلی باحال بود!
74	The movie was very enjoyable. (خنثی)	فیلم بسیار لذت‌بخش بود.
74	The film was exceptionally well-received. (رسمی)	این فیلم به‌طور استثنایی مورد استقبال قرار گرفت.
    """.trimIndent()
    source.lineSequence().mapNotNull { line ->
        val parts = line.split('\t', limit = 3)
        if (parts.size == 3) {
            val lessonNumber = parts[0].toIntOrNull()
            if (lessonNumber != null) lessonNumber to (parts[1] to parts[2]) else null
        } else null
    }.groupBy({ it.first }, { it.second })
}
