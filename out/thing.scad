difference () {
  union () {
    translate ([30, 0, 0]) {
      cylinder ($fn=100, h=15, r=10, center=true);
    }
    translate ([-30, 0, 0]) {
      cylinder ($fn=100, h=15, r=10, center=true);
    }
    cube ([60, 20, 15], center=true);
  }
  translate ([-25, 0, 0]) {
    cylinder ($fn=100, h=30, r=2, center=true);
  }
  translate ([-15, 0, 0]) {
    cylinder ($fn=100, h=30, r=2, center=true);
  }
  translate ([-5, 0, 0]) {
    cylinder ($fn=100, h=30, r=2, center=true);
  }
  translate ([5, 0, 0]) {
    cylinder ($fn=100, h=30, r=2, center=true);
  }
  translate ([15, 0, 0]) {
    cylinder ($fn=100, h=30, r=2, center=true);
  }
  translate ([25, 0, 0]) {
    cylinder ($fn=100, h=30, r=2, center=true);
  }
  translate ([0, 14, 0]) {
    cube ([80, 20, 9], center=true);
  }
  translate ([0, -14, 0]) {
    cube ([80, 20, 9], center=true);
  }
  translate ([35.1, 0, 0]) {
    cube ([10, 20, 9], center=true);
  }
  translate ([-35.1, 0, 0]) {
    cube ([10, 20, 9], center=true);
  }
}
